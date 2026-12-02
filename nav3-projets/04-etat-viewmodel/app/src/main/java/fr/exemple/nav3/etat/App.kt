package fr.exemple.nav3.etat

import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable

/*
 * ═══════════════════════════════════════════════════════════════════════════
 *  PROJET 04 — Garder les données d'un écran, et le ViewModel
 * ═══════════════════════════════════════════════════════════════════════════
 *
 *  Deux questions de débutant :
 *
 *  1) « J'ai tapé du texte, je change d'écran, je reviens… mon texte a disparu ! »
 *     → Solution : rememberSaveable + le décorateur rememberSaveableStateHolderNavEntryDecorator.
 *
 *  2) « Où est-ce que je charge mes données (réseau, base de données) ? »
 *     → Dans un ViewModel : un objet qui garde les données d'UN écran et qui survit
 *       aux rotations. Avec le décorateur rememberViewModelStoreNavEntryDecorator,
 *       chaque écran de la pile a SON propre ViewModel, détruit quand l'écran est retiré.
 *
 *  Un « décorateur », c'est un service supplémentaire que Navigation 3 ajoute
 *  automatiquement autour de chaque écran de la pile.
 */

@Serializable data object NoteList : NavKey
@Serializable data class NoteDetail(val noteId: Int) : NavKey

@Composable
fun App() {
    val backStack = rememberNavBackStack(NoteList)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },

        // ★ Les deux décorateurs :
        entryDecorators = listOf(
            // conserve les rememberSaveable de chaque écran (texte saisi, défilement…)
            rememberSaveableStateHolderNavEntryDecorator(),
            // donne à chaque écran son propre « rangement » de ViewModels
            rememberViewModelStoreNavEntryDecorator(),
        ),

        entryProvider = entryProvider {
            entry<NoteList> {
                NoteListScreen(stack = backStack, onOpen = { id -> backStack.add(NoteDetail(id)) })
            }
            entry<NoteDetail> { key ->
                // ★ On crée (ou on récupère) le ViewModel de CET écran.
                // Les accolades indiquent comment le construire : avec l'id de la note.
                // Si l'écran est redessiné, c'est le MÊME ViewModel qui est renvoyé.
                val vm = viewModel { NoteDetailViewModel(key.noteId) }

                NoteDetailScreen(
                    vm = vm,
                    stack = backStack,
                    onBack = { backStack.removeLastOrNull() },
                    onNext = { backStack.add(NoteDetail(key.noteId % NoteRepository.COUNT + 1)) },
                )
            }
        },
    )
}

@Composable
fun NoteListScreen(stack: List<NavKey>, onOpen: (Int) -> Unit) {
    // rememberSaveable : comme remember, mais la valeur est aussi SAUVEGARDÉE.
    // Grâce au décorateur, elle est conservée quand on ouvre une note puis qu'on revient.
    // 🧪 Essayez de remplacer rememberSaveable par remember : le texte sera perdu !
    var filter by rememberSaveable { mutableStateOf("") }

    AppScreen("Notes", stack) {
        Text(
            "ViewModels créés : ${ViewModelStats.created} — détruits : ${ViewModelStats.cleared}",
            style = MaterialTheme.typography.labelLarge,
        )
        OutlinedTextField(
            value = filter,
            onValueChange = { filter = it },
            label = { Text("Filtrer (tapez « projet »)") },
        )
        // Faites défiler la liste, ouvrez une note, revenez : la position est conservée.
        LazyColumn {
            items(NoteRepository.titles.filter { it.second.contains(filter, ignoreCase = true) }, key = { it.first }) { (id, title) ->
                ListItem(headlineContent = { Text(title) }, modifier = Modifier.clickable { onOpen(id) })
                HorizontalDivider()
            }
        }
    }
}

@Composable
fun NoteDetailScreen(vm: NoteDetailViewModel, stack: List<NavKey>, onBack: () -> Unit, onNext: () -> Unit) {
    // On « écoute » les données du ViewModel : à chaque changement, l'écran se redessine.
    val state by vm.uiState.collectAsStateWithLifecycle()

    AppScreen("Note ${vm.noteId}", stack, onBack) {
        Text("Cet écran utilise le ViewModel n°${vm.instanceNumber}", style = MaterialTheme.typography.labelLarge)
        when (val s = state) {
            NoteUiState.Loading -> CircularProgressIndicator() // chargement en cours…
            is NoteUiState.Loaded -> {
                Text(s.title, style = MaterialTheme.typography.headlineSmall)
                Text(s.body)
            }
        }
        Button(onClick = onNext) { Text("Note suivante → nouvel écran, nouveau ViewModel") }
        OutlinedButton(onClick = onBack) { Text("Retour → ce ViewModel sera détruit") }
    }
}

/** Les deux états possibles de l'écran : « en chargement » ou « chargé ». */
sealed interface NoteUiState {
    data object Loading : NoteUiState
    data class Loaded(val title: String, val body: String) : NoteUiState
}

/**
 * Le ViewModel de l'écran « détail d'une note ».
 * Il charge la note au démarrage et expose le résultat dans [uiState].
 */
class NoteDetailViewModel(val noteId: Int) : ViewModel() {
    // Numéro de ce ViewModel, pour voir à l'écran quand un nouveau est créé.
    val instanceNumber = ++ViewModelStats.created

    // MutableStateFlow = une valeur qu'on peut modifier et que l'écran peut « écouter ».
    private val _uiState = MutableStateFlow<NoteUiState>(NoteUiState.Loading)
    val uiState: StateFlow<NoteUiState> = _uiState.asStateFlow()

    init {
        Log.d("Nav3", "ViewModel n°$instanceNumber créé pour la note $noteId")
        // viewModelScope.launch = lancer une tâche en arrière-plan liée à ce ViewModel.
        // Si le ViewModel est détruit, la tâche est annulée automatiquement.
        viewModelScope.launch {
            _uiState.value = NoteRepository.load(noteId)
        }
    }

    // Appelé automatiquement quand l'écran est retiré de la pile.
    override fun onCleared() {
        ViewModelStats.cleared++
        Log.d("Nav3", "ViewModel n°$instanceNumber détruit (note $noteId)")
    }
}

/** Compteurs affichés sur la liste, pour VOIR le cycle de vie des ViewModels. */
object ViewModelStats {
    var created by mutableIntStateOf(0)
    var cleared by mutableIntStateOf(0)
}

/** Fausse source de données (dans une vraie appli : serveur ou base de données). */
object NoteRepository {
    const val COUNT = 40
    val titles: List<Pair<Int, String>> =
        (1..COUNT).map { it to "Note n°$it — ${listOf("courses", "projet", "voyage", "lecture")[it % 4]}" }

    suspend fun load(id: Int): NoteUiState.Loaded {
        delay(700) // on fait semblant d'attendre le réseau pendant 0,7 seconde
        return NoteUiState.Loaded(
            title = titles.first { it.first == id }.second,
            body = "Contenu de la note $id. Revenez en arrière : ce ViewModel sera détruit (onglet Logcat, filtre « Nav3 »).",
        )
    }
}
