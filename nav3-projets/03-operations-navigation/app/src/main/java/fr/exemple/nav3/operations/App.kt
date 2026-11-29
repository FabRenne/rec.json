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

@Serializable data object Login : NavKey
@Serializable data object Home : NavKey
@Serializable data object Cart : NavKey
@Serializable data object Address : NavKey
@Serializable data object Payment : NavKey
@Serializable data class Confirmation(val orderId: String) : NavKey

@Composable
fun App() {
    val backStack = rememberNavBackStack(Login)
    val navigator = rememberNavigator(backStack)

    NavDisplay(
        backStack = backStack,
        onBack = { navigator.goBack() },
        entryProvider = entryProvider {
            entry<Login> {
                AppScreen("Connexion", backStack) {
                    Text("« replace » remplace l'écran courant : après connexion, le retour quitte l'appli au lieu de revenir ici.")
                    Button(onClick = { navigator.replace(Home) }) { Text("Se connecter (replace)") }
                }
            }
            entry<Home> {
                AppScreen("Accueil", backStack) {
                    Button(onClick = { navigator.goTo(Cart) }) { Text("Voir le panier") }
                    OutlinedButton(onClick = { navigator.goTo(Cart); navigator.goTo(Cart) }) {
                        Text("Cliquer 2× sur « panier » (single top)")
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
                        // On ferme le tunnel puis on affiche la confirmation : pile = [Home, Confirmation]
                        navigator.popUpTo(Home)
                        navigator.goTo(Confirmation(orderId = "CMD-" + (1000..9999).random()))
                    }) { Text("Payer") }
                    OutlinedButton(onClick = { navigator.popUpTo(Cart) }) {
                        Text("Abandonner (popUpTo Panier)")
                    }
                }
            }
            entry<Confirmation> { key ->
                AppScreen("Merci !", backStack, onBack = { navigator.goBack() }) {
                    Text("Commande ${key.orderId} validée.", style = MaterialTheme.typography.titleLarge)
                    Text("Le retour ramène à l'accueil : le tunnel de paiement a été retiré de la pile.")
                    Button(onClick = { navigator.popUpTo(Home) }) { Text("Retour à l'accueil") }
                }
            }
        },
    )
}
