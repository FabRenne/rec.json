package fr.exemple.nav3.liensprofonds.home

import android.content.Intent
import android.net.Uri
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.ui.platform.LocalContext
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import fr.exemple.nav3.liensprofonds.AppScreen
import fr.exemple.nav3.liensprofonds.cart.Cart
import fr.exemple.nav3.liensprofonds.catalog.ProductList
import fr.exemple.nav3.liensprofonds.navigation.Navigator
import fr.exemple.nav3.liensprofonds.profile.Profile
import kotlinx.serialization.Serializable

@Serializable
data object Home : NavKey

fun EntryProviderScope<NavKey>.homeEntries(navigator: Navigator) {
    entry<Home> {
        val context = LocalContext.current
        // Simule un clic sur un lien externe : l'Intent revient dans onNewIntent().
        fun openLink(link: String) {
            context.startActivity(
                Intent(Intent.ACTION_VIEW, Uri.parse(link)).setPackage(context.packageName),
            )
        }
        AppScreen("Accueil", navigator.stack) {
            Button(onClick = { navigator.goTo(ProductList) }) { Text("Catalogue") }
            Button(onClick = { navigator.goTo(Cart) }) { Text("Panier") }
            Button(onClick = { navigator.goTo(Profile) }) { Text("Profil") }

            Text("Tester les deep links", style = MaterialTheme.typography.titleMedium)
            OutlinedButton(onClick = { openLink("nav3demo://produit/p2") }) { Text("nav3demo://produit/p2") }
            OutlinedButton(onClick = { openLink("https://exemple.com/panier") }) { Text("https://exemple.com/panier") }
        }
    }
}
