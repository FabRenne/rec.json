package fr.exemple.nav3.liensprofonds.catalog

import androidx.compose.foundation.clickable
import androidx.compose.material3.Button
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import fr.exemple.nav3.liensprofonds.AppScreen
import fr.exemple.nav3.liensprofonds.cart.Cart
import fr.exemple.nav3.liensprofonds.navigation.Navigator
import kotlinx.serialization.Serializable

// Les clés de la partie « catalogue » sont rangées avec elle, dans ce fichier.
@Serializable
data object ProductList : NavKey

@Serializable
data class ProductDetail(val productId: String) : NavKey

private val products = mapOf("p1" to "Casque audio", "p2" to "Clavier mécanique", "p3" to "Souris sans fil")

/**
 * Toutes les entrées de la partie « catalogue ».
 * App.kt l'appelle dans entryProvider { catalogEntries(navigator) }.
 * (Si vous venez de Navigation 2 : cela remplace navigation<Graphe> { … }.)
 */
fun EntryProviderScope<NavKey>.catalogEntries(navigator: Navigator) {
    entry<ProductList> {
        AppScreen("Catalogue", navigator.stack, onBack = { navigator.goBack() }) {
            products.forEach { (id, name) ->
                ListItem(
                    headlineContent = { Text(name) },
                    supportingContent = { Text("id = $id") },
                    modifier = Modifier.clickable { navigator.goTo(ProductDetail(id)) },
                )
            }
        }
    }
    entry<ProductDetail> { key ->
        AppScreen(products[key.productId] ?: "Produit inconnu", navigator.stack, onBack = { navigator.goBack() }) {
            Text("Identifiant : ${key.productId}", style = MaterialTheme.typography.bodyLarge)
            Button(onClick = { navigator.goTo(Cart) }) { Text("Ajouter au panier") }
        }
    }
}
