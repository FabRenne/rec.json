package fr.exemple.nav3.operations

import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import kotlinx.serialization.Serializable

/*
 * ═══════════════════════════════════════════════════════════════════════════
 *  PROJET 03 — Les opérations de navigation courantes
 * ═══════════════════════════════════════════════════════════════════════════
 *
 *  Scénario : une boutique.
 *    Connexion → Accueil → Panier → Adresse → Paiement → Confirmation
 *
 *  Lisez d'abord Navigator.kt : il explique chaque opération (goTo, goBack,
 *  replace, popUpTo, resetTo) avec un petit dessin de la pile.
 */

@Serializable data object Login : NavKey
@Serializable data object Home : NavKey
@Serializable data object Cart : NavKey
@Serializable data object Address : NavKey
@Serializable data object Payment : NavKey
@Serializable data class Confirmation(val orderId: String) : NavKey

@Composable
fun App() {
    val backStack = rememberNavBackStack(Login) // on démarre sur l'écran de connexion
    val navigator = rememberNavigator(backStack)

    NavDisplay(
        backStack = backStack,
        onBack = { navigator.goBack() },
        entryProvider = entryProvider {

            entry<Login> {
                AppScreen("Connexion", backStack) {
                    Text("On utilise « replace » : l'écran Connexion est REMPLACÉ par l'Accueil.")
                    Text("Résultat : après connexion, le bouton retour ferme l'appli au lieu de revenir ici.")
                    Button(onClick = { navigator.replace(Home) }) { Text("Se connecter") }
                }
            }

            entry<Home> {
                AppScreen("Accueil", backStack) {
                    Button(onClick = { navigator.goTo(Cart) }) { Text("Voir le panier") }
                    // Démonstration : on demande deux fois d'ouvrir le panier.
                    // goTo() ne l'ajoute qu'une seule fois.
                    OutlinedButton(onClick = { navigator.goTo(Cart); navigator.goTo(Cart) }) {
                        Text("Ouvrir le panier 2 fois de suite")
                    }
                    TextButton(onClick = { navigator.resetTo(Login) }) { Text("Se déconnecter (resetTo)") }
                }
            }

            entry<Cart> {
                AppScreen("Panier", backStack, onBack = { navigator.goBack() }) {
                    Text("2 articles — 198 €")
                    Button(onClick = { navigator.goTo(Address) }) { Text("Commander") }
                }
            }

            entry<Address> {
                AppScreen("Adresse de livraison", backStack, onBack = { navigator.goBack() }) {
                    Text("12 rue des Lilas, 35000 Rennes")
                    Button(onClick = { navigator.goTo(Payment) }) { Text("Continuer") }
                }
            }

            entry<Payment> {
                AppScreen("Paiement", backStack, onBack = { navigator.goBack() }) {
                    Button(onClick = {
                        // 1. On referme tout le tunnel de commande : la pile redevient [Home]
                        navigator.popUpTo(Home)
                        // 2. On ouvre la confirmation : la pile devient [Home, Confirmation]
                        navigator.goTo(Confirmation(orderId = "CMD-" + (1000..9999).random()))
                    }) { Text("Payer") }

                    // Abandon : on revient directement au panier, en sautant l'écran Adresse.
                    OutlinedButton(onClick = { navigator.popUpTo(Cart) }) {
                        Text("Abandonner et revenir au panier")
                    }
                }
            }

            entry<Confirmation> { key ->
                AppScreen("Merci !", backStack, onBack = { navigator.goBack() }) {
                    Text("Commande ${key.orderId} validée.", style = MaterialTheme.typography.titleLarge)
                    Text("Appuyez sur retour : vous arrivez à l'accueil, pas au paiement. Le tunnel a bien été retiré de la pile.")
                    Button(onClick = { navigator.popUpTo(Home) }) { Text("Retour à l'accueil") }
                }
            }
        },
    )
}
