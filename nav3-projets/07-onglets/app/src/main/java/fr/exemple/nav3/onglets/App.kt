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

// Racines des onglets
@Serializable data object HomeTab : NavKey
@Serializable data object SearchTab : NavKey
@Serializable data object ProfileTab : NavKey

// Écrans internes aux onglets
@Serializable data class Article(val id: String) : NavKey
@Serializable data class Results(val query: String) : NavKey
@Serializable data object EditProfile : NavKey

enum class Tab(val root: NavKey, val label: String, val icon: ImageVector) {
    HOME(HomeTab, "Accueil", Icons.Default.Home),
    SEARCH(SearchTab, "Recherche", Icons.Default.Search),
    PROFILE(ProfileTab, "Profil", Icons.Default.Person),
}

@Composable
fun App() {
    // Une pile sauvegardée PAR onglet : chaque onglet garde son historique.
    val stacks: Map<Tab, NavBackStack<NavKey>> = Tab.entries.associateWith { tab -> key(tab) { rememberNavBackStack(tab.root) } }
    var current by rememberSaveable { mutableStateOf(Tab.HOME) }
    val currentStack = stacks.getValue(current)

    // Pile affichée : l'onglet Accueil reste toujours « dessous ».
    // Ainsi, un retour depuis la racine d'un autre onglet ramène à l'Accueil,
    // et l'état des écrans de l'Accueil est conservé.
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
                                // Re-toucher l'onglet actif : retour à sa racine.
                                val stack = stacks.getValue(tab)
                                while (stack.size > 1) stack.removeAt(stack.lastIndex)
                            } else {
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
                    currentStack.size > 1 -> { currentStack.removeLastOrNull() }
                    current != Tab.HOME -> { current = Tab.HOME }
                }
            },
            entryDecorators = listOf(
                rememberSaveableStateHolderNavEntryDecorator(),
                rememberViewModelStoreNavEntryDecorator(),
            ),
            entryProvider = entryProvider {
                appEntries(stack = displayed, navigate = { currentStack.add(it) }, back = { currentStack.removeLastOrNull() })
            },
        )
    }
}

fun EntryProviderScope<NavKey>.appEntries(stack: List<NavKey>, navigate: (NavKey) -> Unit, back: () -> Unit) {
    entry<HomeTab> {
        AppScreen("Accueil", stack) {
            Text("À la une", style = MaterialTheme.typography.titleMedium)
            listOf("a1" to "Navigation 3 est stable", "a2" to "Les scènes adaptatives", "a3" to "Migrer depuis Nav 2").forEach { (id, title) ->
                ListItem(headlineContent = { Text(title) }, modifier = Modifier.clickable { navigate(Article(id)) })
            }
        }
    }
    entry<Article> { key ->
        AppScreen("Article ${key.id}", stack, onBack = back) {
            Text("Contenu de l'article ${key.id}. Changez d'onglet puis revenez : vous êtes toujours ici.")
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
            Text("Le texte saisi est conservé tant que cet écran reste dans la pile affichée.")
        }
    }
}
