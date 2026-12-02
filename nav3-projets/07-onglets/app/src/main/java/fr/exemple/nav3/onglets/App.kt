package fr.exemple.nav3.onglets

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import kotlinx.serialization.Serializable

/*
 * ═══════════════════════════════════════════════════════════════════════════
 *  PROJET 07 — Une barre d'onglets en bas de l'écran
 * ═══════════════════════════════════════════════════════════════════════════
 *
 *  Comportement attendu (comme dans la plupart des applis) :
 *   - chaque onglet garde SON historique : si j'ouvre un article dans « Accueil »,
 *     que je vais dans « Profil » puis reviens, je retrouve mon article ;
 *   - retour depuis le premier écran d'un onglet → on revient à l'onglet Accueil ;
 *   - toucher l'onglet déjà sélectionné → on revient au début de cet onglet.
 *
 *  L'astuce : UNE PILE PAR ONGLET.
 *
 *     Accueil   : [HomeTab, Article("a1")]
 *     Recherche : [SearchTab, Results("kotlin")]
 *     Profil    : [ProfileTab]
 *
 *  Et on montre à NavDisplay : la pile de l'Accueil + la pile de l'onglet choisi.
 */

// Le premier écran de chaque onglet
@Serializable data object HomeTab : NavKey
@Serializable data object SearchTab : NavKey
@Serializable data object ProfileTab : NavKey

// Les écrans qu'on ouvre à l'intérieur des onglets
@Serializable data class Article(val id: String) : NavKey
@Serializable data class Results(val query: String) : NavKey
@Serializable data object EditProfile : NavKey

/** La liste des onglets : premier écran, texte et icône. */
enum class Tab(val root: NavKey, val label: String, val icon: ImageVector) {
    HOME(HomeTab, "Accueil", Icons.Default.Home),
    SEARCH(SearchTab, "Recherche", Icons.Default.Search),
    PROFILE(ProfileTab, "Profil", Icons.Default.Person),
}

@Composable
fun App() {
    // ★ Une pile sauvegardée PAR onglet.
    // « key(tab) » donne un nom unique à chaque pile pour que la sauvegarde ne les mélange pas.
    val stacks: Map<Tab, NavBackStack<NavKey>> =
        Tab.entries.associateWith { tab -> key(tab) { rememberNavBackStack(tab.root) } }

    // L'onglet sélectionné (sauvegardé lui aussi).
    var current by rememberSaveable { mutableStateOf(Tab.HOME) }
    val currentStack = stacks.getValue(current)

    // ★ La pile à afficher : celle de l'Accueil, plus celle de l'onglet choisi.
    //   Exemple sur l'onglet Recherche : [HomeTab, SearchTab, Results("kotlin")]
    //   Ainsi, le retour depuis SearchTab ramène naturellement sur HomeTab.
    val homeStack = stacks.getValue(Tab.HOME)
    val displayed: List<NavKey> = if (current == Tab.HOME) homeStack else homeStack + currentStack

    Scaffold(
        bottomBar = {
            NavigationBar {
                Tab.entries.forEach { tab ->
                    NavigationBarItem(
                        selected = tab == current,
                        onClick = {
                            if (tab == current) {
                                // Onglet déjà sélectionné : on revient à son premier écran.
                                val stack = stacks.getValue(tab)
                                while (stack.size > 1) stack.removeAt(stack.lastIndex)
                            } else {
                                // Autre onglet : on change simplement d'onglet.
                                // Sa pile n'est pas touchée : on retrouve où on en était.
                                current = tab
                            }
                        },
                        icon = { Icon(tab.icon, contentDescription = null) },
                        label = { Text(tab.label) },
                    )
                }
            }
        },
    ) { padding ->
        NavDisplay(
            backStack = displayed,
            modifier = Modifier
                .padding(padding)
                .consumeWindowInsets(padding),
            onBack = {
                when {
                    // Il y a des écrans ouverts dans cet onglet : on retire le dernier.
                    currentStack.size > 1 -> { currentStack.removeLastOrNull() }
                    // On est au début d'un onglet (pas l'Accueil) : on retourne à l'Accueil.
                    current != Tab.HOME -> { current = Tab.HOME }
                }
            },
            entryDecorators = listOf(
                rememberSaveableStateHolderNavEntryDecorator(),
                rememberViewModelStoreNavEntryDecorator(),
            ),
            entryProvider = entryProvider {
                // Les entrées sont rangées dans une fonction à part, plus bas, pour la lisibilité.
                appEntries(
                    stack = displayed,
                    navigate = { currentStack.add(it) }, // on ouvre l'écran DANS l'onglet courant
                    back = { currentStack.removeLastOrNull() },
                )
            },
        )
    }
}

/**
 * Toutes les entrées de l'appli, regroupées dans une fonction.
 * « EntryProviderScope<NavKey>.appEntries » veut dire : cette fonction s'utilise
 * à l'intérieur de entryProvider { ... }, comme si on avait écrit les entry<> sur place.
 */
fun EntryProviderScope<NavKey>.appEntries(stack: List<NavKey>, navigate: (NavKey) -> Unit, back: () -> Unit) {
    entry<HomeTab> {
        AppScreen("Accueil", stack) {
            Text("À la une", style = MaterialTheme.typography.titleMedium)
            listOf("a1" to "Navigation 3 expliquée simplement", "a2" to "Les scènes adaptatives", "a3" to "Bien démarrer avec Compose")
                .forEach { (id, title) ->
                    ListItem(headlineContent = { Text(title) }, modifier = Modifier.clickable { navigate(Article(id)) })
                }
        }
    }
    entry<Article> { key ->
        AppScreen("Article ${key.id}", stack, onBack = back) {
            Text("Contenu de l'article ${key.id}.")
            Text("🧪 Allez dans l'onglet Profil puis revenez sur Accueil : vous êtes toujours sur cet article.")
        }
    }
    entry<SearchTab> {
        var query by rememberSaveable { mutableStateOf("kotlin") }
        AppScreen("Recherche", stack) {
            OutlinedTextField(value = query, onValueChange = { query = it }, label = { Text("Rechercher") })
            Button(onClick = { navigate(Results(query)) }, enabled = query.isNotBlank()) { Text("Lancer la recherche") }
        }
    }
    entry<Results> { key ->
        AppScreen("Résultats : ${key.query}", stack, onBack = back) {
            (1..5).forEach { i ->
                ListItem(
                    headlineContent = { Text("Résultat $i pour « ${key.query} »") },
                    modifier = Modifier.clickable { navigate(Article("${key.query}-$i")) },
                )
            }
        }
    }
    entry<ProfileTab> {
        AppScreen("Profil", stack) {
            Text("Camille Martin", style = MaterialTheme.typography.headlineSmall)
            Button(onClick = { navigate(EditProfile) }) { Text("Modifier le profil") }
        }
    }
    entry<EditProfile> {
        var name by rememberSaveable { mutableStateOf("Camille Martin") }
        AppScreen("Modifier le profil", stack, onBack = back) {
            OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Nom") })
        }
    }
}
