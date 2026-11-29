package fr.exemple.nav3.animations

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import kotlinx.serialization.Serializable

@Serializable data object Home : NavKey
@Serializable data object SlideDemo : NavKey
@Serializable data object FadeDemo : NavKey
@Serializable data object ZoomDemo : NavKey
@Serializable data object SheetDemo : NavKey

private const val DUREE = 450

@Composable
fun App() {
    val backStack = rememberNavBackStack(Home)
    val back: () -> Unit = { backStack.removeLastOrNull() }

    NavDisplay(
        backStack = backStack,
        onBack = back,
        // Transition GLOBALE quand on avance : le nouvel écran arrive par la droite,
        // l'ancien ne recule que d'un tiers (effet parallaxe).
        transitionSpec = {
            slideInHorizontally(tween(DUREE)) { it } togetherWith
                slideOutHorizontally(tween(DUREE)) { -it / 3 }
        },
        // Transition GLOBALE au retour : l'inverse.
        popTransitionSpec = {
            slideInHorizontally(tween(DUREE)) { -it / 3 } togetherWith
                slideOutHorizontally(tween(DUREE)) { it }
        },
        entryProvider = entryProvider {
            entry<Home> {
                AppScreen("Animations", backStack) {
                    Text("Chaque bouton ouvre un écran avec une transition différente.")
                    Button(onClick = { backStack.add(SlideDemo) }) { Text("Glissement (transition globale)") }
                    Button(onClick = { backStack.add(FadeDemo) }) { Text("Fondu (métadonnées de l'entrée)") }
                    Button(onClick = { backStack.add(ZoomDemo) }) { Text("Zoom (métadonnées de l'entrée)") }
                    Button(onClick = { backStack.add(SheetDemo) }) { Text("Feuille du bas (verticale)") }
                }
            }

            entry<SlideDemo> {
                DemoScreen("Glissement", "Transition définie sur NavDisplay (transitionSpec / popTransitionSpec).", backStack, back)
            }

            // Transition propre à UN écran : elle a priorité sur la transition globale.
            entry<FadeDemo>(
                metadata = NavDisplay.transitionSpec {
                    fadeIn(tween(DUREE)) togetherWith fadeOut(tween(DUREE))
                } + NavDisplay.popTransitionSpec {
                    fadeIn(tween(DUREE)) togetherWith fadeOut(tween(DUREE))
                },
            ) {
                DemoScreen("Fondu", "NavDisplay.transitionSpec { … } passé en metadata de l'entrée.", backStack, back)
            }

            entry<ZoomDemo>(
                metadata = NavDisplay.transitionSpec {
                    (scaleIn(tween(DUREE), initialScale = 0.8f) + fadeIn(tween(DUREE))) togetherWith
                        fadeOut(tween(DUREE))
                } + NavDisplay.popTransitionSpec {
                    fadeIn(tween(DUREE)) togetherWith
                        (scaleOut(tween(DUREE), targetScale = 0.8f) + fadeOut(tween(DUREE)))
                },
            ) {
                DemoScreen("Zoom", "scaleIn + fadeIn à l'ouverture, l'inverse à la fermeture.", backStack, back)
            }

            entry<SheetDemo>(
                metadata = NavDisplay.transitionSpec {
                    slideInVertically(tween(DUREE)) { it } togetherWith ExitTransition.KeepUntilTransitionsFinished
                } + NavDisplay.popTransitionSpec {
                    EnterTransition.None togetherWith slideOutVertically(tween(DUREE)) { it }
                },
            ) {
                DemoScreen("Feuille du bas", "L'écran monte depuis le bas ; l'écran précédent reste en place.", backStack, back)
            }
        },
    )
}

@Composable
fun DemoScreen(title: String, explanation: String, stack: List<NavKey>, onBack: () -> Unit) {
    AppScreen(title, stack, onBack) {
        Text(explanation)
        Text("Essayez aussi le geste retour prédictif (Android 14+) : glissez depuis le bord de l'écran sans relâcher.")
        OutlinedButton(onClick = onBack) { Text("Retour") }
    }
}
