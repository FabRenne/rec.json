package fr.exemple.nav3.premierecran

import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import kotlinx.serialization.Serializable

// Étape 1 : une clé par destination. @Serializable permet de sauvegarder la pile.
@Serializable
data object Home : NavKey

@Serializable
data object Settings : NavKey

@Serializable
data object About : NavKey

@Composable
fun App() {
    // Étape 2 : la pile de navigation. Elle survit aux rotations et à la mort du processus.
    val backStack = rememberNavBackStack(Home)

    // Étape 3 : NavDisplay affiche toujours le DERNIER élément de la pile.
    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {
            entry<Home> {
                HomeScreen(
                    stack = backStack,
                    onOpenSettings = { backStack.add(Settings) },
                    onOpenAbout = { backStack.add(About) },
                )
            }
            entry<Settings> {
                SettingsScreen(
                    stack = backStack,
                    onBack = { backStack.removeLastOrNull() },
                    onOpenAbout = { backStack.add(About) },
                )
            }
            entry<About> {
                AboutScreen(stack = backStack, onBack = { backStack.removeLastOrNull() })
            }
        },
    )
}

// Les écrans ne connaissent pas la pile : ils reçoivent des lambdas.
// (Le paramètre `stack` sert uniquement à l'afficher pour la démonstration.)

@Composable
fun HomeScreen(stack: List<NavKey>, onOpenSettings: () -> Unit, onOpenAbout: () -> Unit) {
    AppScreen(title = "Accueil", stack = stack) {
        Text("Bienvenue ! Chaque bouton ajoute une clé à la pile.", style = MaterialTheme.typography.bodyLarge)
        Button(onClick = onOpenSettings) { Text("Ouvrir les paramètres") }
        OutlinedButton(onClick = onOpenAbout) { Text("À propos") }
    }
}

@Composable
fun SettingsScreen(stack: List<NavKey>, onBack: () -> Unit, onOpenAbout: () -> Unit) {
    AppScreen(title = "Paramètres", stack = stack, onBack = onBack) {
        Text("Le bouton retour (ou le geste système) appelle backStack.removeLastOrNull().")
        Button(onClick = onOpenAbout) { Text("À propos") }
    }
}

@Composable
fun AboutScreen(stack: List<NavKey>, onBack: () -> Unit) {
    AppScreen(title = "À propos", stack = stack, onBack = onBack) {
        Text("Exemple 01 du tutoriel Navigation 3 : clés, pile et NavDisplay.")
    }
}
