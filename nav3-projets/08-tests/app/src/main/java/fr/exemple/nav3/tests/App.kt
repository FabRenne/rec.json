package fr.exemple.nav3.tests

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
@Serializable data object Settings : NavKey
@Serializable data object Cart : NavKey
@Serializable data object Address : NavKey
@Serializable data object Payment : NavKey

@Composable
fun App() {
    val backStack = rememberNavBackStack(Home)
    val navigator = rememberNavigator(backStack)

    NavDisplay(
        backStack = backStack,
        onBack = { navigator.goBack() },
        entryProvider = entryProvider {
            entry<Home> {
                AppScreen("Accueil", backStack) {
                    Button(onClick = { navigator.goTo(Settings) }) { Text("Ouvrir les paramètres") }
                    Button(onClick = { navigator.goTo(Cart) }) { Text("Voir le panier") }
                }
            }
            entry<Settings> {
                AppScreen("Paramètres", backStack, onBack = { navigator.goBack() }) {
                    Text("Aucun réglage pour l'instant.")
                }
            }
            entry<Cart> {
                AppScreen("Panier", backStack, onBack = { navigator.goBack() }) {
                    Button(onClick = { navigator.goTo(Address) }) { Text("Commander") }
                }
            }
            entry<Address> {
                AppScreen("Adresse", backStack, onBack = { navigator.goBack() }) {
                    Button(onClick = { navigator.goTo(Payment) }) { Text("Continuer") }
                }
            }
            entry<Payment> {
                AppScreen("Paiement", backStack, onBack = { navigator.goBack() }) {
                    OutlinedButton(onClick = { navigator.popUpTo(Cart) }) { Text("Abandonner") }
                }
            }
        },
    )
}
