package fr.exemple.nav3.liensprofonds.cart

import androidx.compose.material3.Text
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import fr.exemple.nav3.liensprofonds.AppScreen
import fr.exemple.nav3.liensprofonds.navigation.Navigator
import kotlinx.serialization.Serializable

@Serializable
data object Cart : NavKey

fun EntryProviderScope<NavKey>.cartEntries(navigator: Navigator) {
    entry<Cart> {
        AppScreen("Panier", navigator.stack, onBack = { navigator.goBack() }) {
            Text("Votre panier est prêt.")
        }
    }
}
