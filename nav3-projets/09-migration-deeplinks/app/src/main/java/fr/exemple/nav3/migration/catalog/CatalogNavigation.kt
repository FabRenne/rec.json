package fr.exemple.nav3.migration.catalog

import androidx.compose.foundation.clickable
import androidx.compose.material3.Button
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import fr.exemple.nav3.migration.AppScreen
import fr.exemple.nav3.migration.cart.Cart
import fr.exemple.nav3.migration.navigation.Navigator
import kotlinx.serialization.Serializable

// Les clés de la fonctionnalité « catalogue » vivent avec elle.
@Serializable
data object ProductList : NavKey

@Serializable
data class ProductDetail(val productId: String) : NavKey

private val products = mapOf("p1" to "Casque audio", "p2" to "Clavier mécanique", "p3" to "Souris sans fil")

/** Équivalent de navigation<CatalogGraph> { … } en Navigation 2. */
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
