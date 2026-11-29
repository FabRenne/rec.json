package fr.exemple.nav3.arguments

import androidx.compose.foundation.clickable
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import kotlinx.serialization.Serializable

// Les arguments sont simplement les propriétés de la clé.
@Serializable
data object ProductList : NavKey

@Serializable
data class ProductDetail(val productId: String, val fromPromo: Boolean = false) : NavKey

/** Passez à false pour utiliser la version « when » de l'entryProvider. */
const val UTILISER_DSL = true

@Composable
fun App() {
    val backStack = rememberNavBackStack(ProductList)
    val actions = Actions(
        openProduct = { product -> backStack.add(ProductDetail(product.id, fromPromo = product.promo)) },
        back = { backStack.removeLastOrNull() },
    )

    NavDisplay(
        backStack = backStack,
        onBack = actions.back,
        entryProvider = if (UTILISER_DSL) dslEntryProvider(backStack, actions) else whenEntryProvider(backStack, actions),
    )
}

class Actions(val openProduct: (Product) -> Unit, val back: () -> Unit)

/** Version DSL : entry<Clé> { clé -> contenu }. */
fun dslEntryProvider(stack: List<NavKey>, actions: Actions): (NavKey) -> NavEntry<NavKey> =
    entryProvider {
        entry<ProductList> { ProductListScreen(stack, actions.openProduct) }
        // La clé typée est reçue en paramètre : pas de parsing, pas de chaîne de caractères.
        entry<ProductDetail> { key -> ProductDetailScreen(key, stack, actions) }
    }

/** Version équivalente avec un simple when. */
fun whenEntryProvider(stack: List<NavKey>, actions: Actions): (NavKey) -> NavEntry<NavKey> =
    { key ->
        when (key) {
            is ProductList -> NavEntry<NavKey>(key) { ProductListScreen(stack, actions.openProduct) }
            is ProductDetail -> NavEntry<NavKey>(key) { ProductDetailScreen(key, stack, actions) }
            else -> error("Clé inconnue : $key")
        }
    }

@Composable
fun ProductListScreen(stack: List<NavKey>, onProductClick: (Product) -> Unit) {
    AppScreen(title = "Catalogue", stack = stack) {
        LazyColumn {
            items(Catalog.products, key = { it.id }) { product ->
                ListItem(
                    headlineContent = { Text(product.name) },
                    supportingContent = { Text(product.price) },
                    trailingContent = { if (product.promo) AssistChip(onClick = {}, label = { Text("Promo") }) },
                    modifier = Modifier.clickable { onProductClick(product) },
                )
                HorizontalDivider()
            }
        }
    }
}

@Composable
fun ProductDetailScreen(key: ProductDetail, stack: List<NavKey>, actions: Actions) {
    val product = Catalog.find(key.productId)
    AppScreen(title = product?.name ?: "Introuvable", stack = stack, onBack = actions.back) {
        if (product == null) {
            Text("Aucun produit avec l'identifiant ${key.productId}")
            return@AppScreen
        }
        if (key.fromPromo) {
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)) {
                Text("🎉 Vous venez d'une promotion !", modifier = Modifier.padding(16.dp))
            }
        }
        Text(product.price, style = MaterialTheme.typography.headlineMedium)
        Text(product.description)
        Text("Arguments reçus : productId=${key.productId}, fromPromo=${key.fromPromo}", style = MaterialTheme.typography.bodySmall)

        Text("Produits similaires", style = MaterialTheme.typography.titleMedium)
        // Ouvrir un autre détail empile une 2e clé du même type, avec d'autres arguments.
        Catalog.products.filter { it.id != product.id }.take(2).forEach { other ->
            TextButton(onClick = { actions.openProduct(other) }) { Text("→ ${other.name}") }
        }
    }
}

data class Product(
    val id: String,
    val name: String,
    val price: String,
    val promo: Boolean,
    val description: String,
)

object Catalog {
    val products = listOf(
        Product("p1", "Casque audio", "79 €", promo = true, description = "Réduction de bruit active, 30 h d'autonomie."),
        Product("p2", "Clavier mécanique", "119 €", promo = false, description = "Switchs tactiles, rétroéclairage."),
        Product("p3", "Souris sans fil", "39 €", promo = false, description = "Capteur 16 000 DPI, 70 g."),
        Product("p4", "Écran 27 pouces", "299 €", promo = true, description = "QHD, 165 Hz, dalle IPS."),
        Product("p5", "Webcam 4K", "149 €", promo = false, description = "Autofocus et micro intégré."),
    )

    fun find(id: String): Product? = products.firstOrNull { it.id == id }
}
