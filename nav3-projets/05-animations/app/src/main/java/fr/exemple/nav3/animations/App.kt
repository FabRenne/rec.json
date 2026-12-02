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

/*
 * ═══════════════════════════════════════════════════════════════════════════
 *  PROJET 05 — Animer le passage d'un écran à l'autre
 * ═══════════════════════════════════════════════════════════════════════════
 *
 *  Une transition = (comment l'écran qui ARRIVE apparaît) togetherWith (comment
 *  l'écran qui PART disparaît).
 *
 *    slideInHorizontally { it }  → arrive depuis la droite (« it » = largeur de l'écran)
 *    slideOutHorizontally { -it } → part vers la gauche
 *    fadeIn() / fadeOut()        → fondu
 *    scaleIn() / scaleOut()      → zoom
 *    tween(450)                  → l'animation dure 450 millisecondes
 *
 *  Il y a deux niveaux :
 *    1. une transition GLOBALE, donnée à NavDisplay (pour tous les écrans) ;
 *    2. une transition pour UN écran précis, donnée dans « metadata » de son entry.
 *       Elle est prioritaire sur la globale.
 */

@Serializable data object Home : NavKey
@Serializable data object SlideDemo : NavKey
@Serializable data object FadeDemo : NavKey
@Serializable data object ZoomDemo : NavKey
@Serializable data object SheetDemo : NavKey

/** Durée des animations en millisecondes. 🧪 Mettez 2000 pour bien les observer ! */
private const val DUREE = 450

@Composable
fun App() {
    val backStack = rememberNavBackStack(Home)
    val back: () -> Unit = { backStack.removeLastOrNull() }

    NavDisplay(
        backStack = backStack,
        onBack = back,

        // 1a. Transition globale quand on AVANCE (add) :
        //     le nouvel écran arrive par la droite, l'ancien recule d'un tiers vers la gauche.
        transitionSpec = {
            slideInHorizontally(tween(DUREE)) { it } togetherWith
                slideOutHorizontally(tween(DUREE)) { -it / 3 }
        },

        // 1b. Transition globale quand on REVIENT (retour) : le mouvement inverse.
        popTransitionSpec = {
            slideInHorizontally(tween(DUREE)) { -it / 3 } togetherWith
                slideOutHorizontally(tween(DUREE)) { it }
        },

        entryProvider = entryProvider {
            entry<Home> {
                AppScreen("Animations", backStack) {
                    Text("Chaque bouton ouvre un écran avec une animation différente.")
                    Button(onClick = { backStack.add(SlideDemo) }) { Text("Glissement (transition globale)") }
                    Button(onClick = { backStack.add(FadeDemo) }) { Text("Fondu") }
                    Button(onClick = { backStack.add(ZoomDemo) }) { Text("Zoom") }
                    Button(onClick = { backStack.add(SheetDemo) }) { Text("Monte depuis le bas") }
                }
            }

            // Cet écran n'a pas de metadata → il utilise la transition globale.
            entry<SlideDemo> {
                DemoScreen("Glissement", "Cet écran utilise la transition globale de NavDisplay.", backStack, back)
            }

            // 2. Transition propre à CET écran, via « metadata ».
            //    On additionne (+) la transition d'ouverture et celle de fermeture.
            entry<FadeDemo>(
                metadata = NavDisplay.transitionSpec {
                    fadeIn(tween(DUREE)) togetherWith fadeOut(tween(DUREE))
                } + NavDisplay.popTransitionSpec {
                    fadeIn(tween(DUREE)) togetherWith fadeOut(tween(DUREE))
                },
            ) {
                DemoScreen("Fondu", "Transition définie dans la metadata de l'entry FadeDemo.", backStack, back)
            }

            entry<ZoomDemo>(
                metadata = NavDisplay.transitionSpec {
                    // Le « + » entre deux animations les joue EN MÊME TEMPS (zoom + fondu).
                    (scaleIn(tween(DUREE), initialScale = 0.8f) + fadeIn(tween(DUREE))) togetherWith
                        fadeOut(tween(DUREE))
                } + NavDisplay.popTransitionSpec {
                    fadeIn(tween(DUREE)) togetherWith
                        (scaleOut(tween(DUREE), targetScale = 0.8f) + fadeOut(tween(DUREE)))
                },
            ) {
                DemoScreen("Zoom", "L'écran grossit en apparaissant et rétrécit en partant.", backStack, back)
            }

            entry<SheetDemo>(
                metadata = NavDisplay.transitionSpec {
                    // KeepUntilTransitionsFinished : l'écran du dessous ne bouge pas.
                    slideInVertically(tween(DUREE)) { it } togetherWith ExitTransition.KeepUntilTransitionsFinished
                } + NavDisplay.popTransitionSpec {
                    // None : l'écran du dessous est déjà là, il n'a pas besoin d'animation.
                    EnterTransition.None togetherWith slideOutVertically(tween(DUREE)) { it }
                },
            ) {
                DemoScreen("Monte depuis le bas", "L'écran monte depuis le bas ; l'écran précédent reste en place.", backStack, back)
            }
        },
    )
}

@Composable
fun DemoScreen(title: String, explanation: String, stack: List<NavKey>, onBack: () -> Unit) {
    AppScreen(title, stack, onBack) {
        Text(explanation)
        Text("Sur Android 14 ou plus : glissez lentement depuis le bord gauche de l'écran sans relâcher. Vous voyez un aperçu de l'écran précédent (« retour prédictif »).")
        OutlinedButton(onClick = onBack) { Text("Retour") }
    }
}
