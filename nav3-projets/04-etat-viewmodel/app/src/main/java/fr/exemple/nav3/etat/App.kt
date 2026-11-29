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

@Serializable data object NoteList : NavKey
@Serializable data class NoteDetail(val noteId: Int) : NavKey

@Composable
fun App() {
    val backStack = rememberNavBackStack(NoteList)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        // Décorateurs : chaque entrée reçoit son état sauvegardable ET son propre ViewModelStore.
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator(),
        ),
        entryProvider = entryProvider {
            entry<NoteList> {
                NoteListScreen(stack = backStack, onOpen = { id -> backStack.add(NoteDetail(id)) })
            }
            entry<NoteDetail> { key ->
                // ViewModel limité à CETTE entrée et initialisé avec la clé.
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
    // rememberSaveable + décorateur : le texte saisi est conservé quand on revient sur cet écran.
    var filter by rememberSaveable { mutableStateOf("") }
    AppScreen("Notes", stack) {
        Text(
            "ViewModels créés : ${ViewModelStats.created} — détruits : ${ViewModelStats.cleared}",
            style = MaterialTheme.typography.labelLarge,
        )
        OutlinedTextField(value = filter, onValueChange = { filter = it }, label = { Text("Filtrer (état conservé)") })
        // La position de défilement (rememberLazyListState) est elle aussi conservée.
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
    val state by vm.uiState.collectAsStateWithLifecycle()
    AppScreen("Note ${vm.noteId}", stack, onBack) {
        Text("Servie par le ViewModel n°${vm.instanceNumber}", style = MaterialTheme.typography.labelLarge)
        when (val s = state) {
            NoteUiState.Loading -> CircularProgressIndicator()
            is NoteUiState.Loaded -> {
                Text(s.title, style = MaterialTheme.typography.headlineSmall)
                Text(s.body)
            }
        }
        Button(onClick = onNext) { Text("Note suivante (nouvelle entrée, nouveau ViewModel)") }
        OutlinedButton(onClick = onBack) { Text("Retour (le ViewModel sera détruit)") }
    }
}

sealed interface NoteUiState {
    data object Loading : NoteUiState
    data class Loaded(val title: String, val body: String) : NoteUiState
}

class NoteDetailViewModel(val noteId: Int) : ViewModel() {
    val instanceNumber = ++ViewModelStats.created

    private val _uiState = MutableStateFlow<NoteUiState>(NoteUiState.Loading)
    val uiState: StateFlow<NoteUiState> = _uiState.asStateFlow()

    init {
        Log.d("Nav3", "ViewModel n°$instanceNumber créé pour la note $noteId")
        viewModelScope.launch {
            _uiState.value = NoteRepository.load(noteId)
        }
    }

    override fun onCleared() {
        ViewModelStats.cleared++
        Log.d("Nav3", "ViewModel n°$instanceNumber détruit (note $noteId)")
    }
}

/** Compteurs observables pour visualiser le cycle de vie des ViewModel. */
object ViewModelStats {
    var created by mutableIntStateOf(0)
    var cleared by mutableIntStateOf(0)
}

object NoteRepository {
    const val COUNT = 40
    val titles: List<Pair<Int, String>> = (1..COUNT).map { it to "Note n°$it — idée ${listOf("courses", "projet", "voyage", "lecture")[it % 4]}" }

    suspend fun load(id: Int): NoteUiState.Loaded {
        delay(700) // simule un accès réseau / base de données
        return NoteUiState.Loaded(
            title = titles.first { it.first == id }.second,
            body = "Contenu de la note $id. Revenez en arrière : ce ViewModel sera détruit (voir Logcat, tag « Nav3 »).",
        )
    }
}
