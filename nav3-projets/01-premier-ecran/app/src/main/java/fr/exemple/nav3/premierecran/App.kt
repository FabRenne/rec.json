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

/*
 * ═══════════════════════════════════════════════════════════════════════════
 *  PROJET 01 — Votre première navigation avec Navigation 3
 * ═══════════════════════════════════════════════════════════════════════════
 *
 *  L'idée à retenir : la navigation, c'est une PILE (comme une pile d'assiettes).
 *
 *    - Ouvrir un écran     = poser une assiette sur le dessus   → backStack.add(...)
 *    - Revenir en arrière  = retirer l'assiette du dessus       → backStack.removeLastOrNull()
 *    - L'écran affiché     = toujours l'assiette du dessus
 *
 *  Il y a 3 étapes, numérotées ①, ② et ③ ci-dessous.
 */

// ─────────────────────────────────────────────────────────────────────────────
// ① LES CLÉS : une « étiquette » par écran de l'application.
//
//   - « data object » : un objet unique. Parfait pour un écran sans paramètre.
//   - « : NavKey »     : on dit à Navigation 3 « ceci est une clé d'écran ».
//   - « @Serializable » : permet à Android de SAUVEGARDER la pile (par exemple
//     quand on tourne le téléphone). ⚠️ À ne jamais oublier, sinon l'appli plante.
// ─────────────────────────────────────────────────────────────────────────────
@Serializable
data object Home : NavKey      // l'écran d'accueil

@Serializable
data object Settings : NavKey  // l'écran des paramètres

@Serializable
data object About : NavKey     // l'écran « À propos »

/**
 * La fonction principale de l'interface, appelée par MainActivity.
 */
@Composable
fun App() {
    // ─────────────────────────────────────────────────────────────────────────
    // ② LA PILE : une liste de clés. On lui donne l'écran de départ : Home.
    //
    //   Au lancement, la pile vaut : [Home]
    //
    //   « remember » = Compose garde la même pile entre deux rafraîchissements
    //   de l'écran. « rememberNavBackStack » la garde même si on tourne le téléphone.
    // ─────────────────────────────────────────────────────────────────────────
    val backStack = rememberNavBackStack(Home)

    // ─────────────────────────────────────────────────────────────────────────
    // ③ L'AFFICHAGE : NavDisplay regarde la pile et affiche le DERNIER élément.
    //   Dès que la pile change, l'écran change tout seul.
    // ─────────────────────────────────────────────────────────────────────────
    NavDisplay(
        // La pile à afficher.
        backStack = backStack,

        // Que faire quand l'utilisateur appuie sur « retour » (bouton ou geste) ?
        // → on retire le dernier élément de la pile.
        onBack = { backStack.removeLastOrNull() },

        // Pour chaque clé, quel écran afficher ? C'est la « table de correspondance ».
        // Lisez « entry<Home> { ... } » comme : « pour la clé Home, affiche ... ».
        entryProvider = entryProvider {
            entry<Home> {
                HomeScreen(
                    stack = backStack,
                    // Quand on clique sur « Ouvrir les paramètres », on AJOUTE Settings
                    // à la pile. Elle devient [Home, Settings] → l'écran Settings s'affiche.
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
            // ⚠️ Si vous créez une nouvelle clé, n'oubliez pas d'ajouter son « entry » ici,
            // sinon l'appli plante en disant qu'elle ne sait pas afficher cette clé.
        },
    )
}

// ─────────────────────────────────────────────────────────────────────────────
// LES ÉCRANS
//
// Bonne pratique : un écran ne touche jamais la pile directement.
// Il reçoit des « lambdas » (des actions, du type () -> Unit) comme onOpenSettings,
// et il les appelle. C'est App() qui décide quoi faire.
//
// (Le paramètre « stack » sert uniquement à afficher la pile en bas de l'écran,
//  pour que vous puissiez voir ce qui se passe.)
// ─────────────────────────────────────────────────────────────────────────────

@Composable
fun HomeScreen(stack: List<NavKey>, onOpenSettings: () -> Unit, onOpenAbout: () -> Unit) {
    AppScreen(title = "Accueil", stack = stack) {
        Text("Bienvenue ! Chaque bouton ajoute une clé à la pile.", style = MaterialTheme.typography.bodyLarge)
        Text("Regardez la ligne « Pile : … » en bas de l'écran.")
        Button(onClick = onOpenSettings) { Text("Ouvrir les paramètres") }
        OutlinedButton(onClick = onOpenAbout) { Text("À propos") }
    }
}

@Composable
fun SettingsScreen(stack: List<NavKey>, onBack: () -> Unit, onOpenAbout: () -> Unit) {
    AppScreen(title = "Paramètres", stack = stack, onBack = onBack) {
        Text("La flèche en haut, le bouton retour du téléphone et le geste retour font tous la même chose : retirer le dernier élément de la pile.")
        Button(onClick = onOpenAbout) { Text("À propos") }
    }
}

@Composable
fun AboutScreen(stack: List<NavKey>, onBack: () -> Unit) {
    AppScreen(title = "À propos", stack = stack, onBack = onBack) {
        Text("Projet 01 du tutoriel Navigation 3 : clés, pile et NavDisplay.")
        Text("Essayez de revenir en arrière jusqu'à l'accueil, puis encore une fois : l'appli se ferme, car la pile n'a plus qu'un élément.")
    }
}
