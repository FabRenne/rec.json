package fr.exemple.nav3.arguments

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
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
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import kotlinx.serialization.Serializable

/*
 * ═══════════════════════════════════════════════════════════════════════════
 *  PROJET 02 — Envoyer des informations à un écran (les « arguments »)
 * ═══════════════════════════════════════════════════════════════════════════
 *
 *  Problème : l'écran « détail produit » doit savoir QUEL produit afficher.
 *  Solution : on met l'information directement DANS la clé.
 */

// Écran sans paramètre → « data object » (il n'en existe qu'un).
@Serializable
data object ProductList : NavKey

// Écran AVEC paramètres → « data class ».
// Chaque produit ouvert crée une clé différente :
//   ProductDetail(productId = "p1")   ProductDetail(productId = "p4", fromPromo = true)
// « = false » est une valeur par défaut : on peut ne pas la préciser.
@Serializable
data class ProductDetail(val productId: String, val fromPromo: Boolean = false) : NavKey

@Composable
fun App() {
    val backStack = rememberNavBackStack(ProductList)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {
            entry<ProductList> {
                ProductListScreen(
                    stack = backStack,
                    // On crée une clé AVEC les informations du produit cliqué.
                    onProductClick = { product ->
                        backStack.add(ProductDetail(productId = product.id, fromPromo = product.promo))
                    },
                )
            }

            // ★ Nouveauté : « key -> ». La lambda reçoit la clé, déjà du bon type.
            // On peut donc lire key.productId et key.fromPromo directement,
            // et l'éditeur de code les propose en autocomplétion.
            entry<ProductDetail> { key ->
                ProductDetailScreen(
                    key = key,
                    stack = backStack,
                    onBack = { backStack.removeLastOrNull() },
                    onProductClick = { other -> backStack.add(ProductDetail(other.id, other.promo)) },
                )
            }
        },
    )

    /*
     * Pour information : on peut écrire exactement la même chose avec un « when »
     * au lieu de « entryProvider { entry<...> } ». Les deux se valent.
     *
     *   entryProvider = { key ->
     *       when (key) {
     *           is ProductList   -> NavEntry(key) { ProductListScreen(...) }
     *           is ProductDetail -> NavEntry(key) { ProductDetailScreen(key, ...) }
     *           else             -> error("Clé inconnue : $key")
     *       }
     *   }
     */
}

@Composable
fun ProductListScreen(stack: List<NavKey>, onProductClick: (Product) -> Unit) {
    AppScreen(title = "Catalogue", stack = stack) {
        Text("Touchez un produit pour ouvrir sa fiche.")
        // LazyColumn = une liste qui défile (comme un RecyclerView).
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
fun ProductDetailScreen(
    key: ProductDetail,
    stack: List<NavKey>,
    onBack: () -> Unit,
    onProductClick: (Product) -> Unit,
) {
    // On utilise l'identifiant reçu dans la clé pour retrouver le produit.
    val product = Catalog.find(key.productId)

    AppScreen(title = product?.name ?: "Introuvable", stack = stack, onBack = onBack) {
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
        Text(
            "Reçu dans la clé : productId = ${key.productId}, fromPromo = ${key.fromPromo}",
            style = MaterialTheme.typography.bodySmall,
        )

        Text("Produits similaires", style = MaterialTheme.typography.titleMedium)
        // Ouvrir un autre produit ajoute une DEUXIÈME clé ProductDetail à la pile,
        // avec un autre identifiant. Le retour ramène au produit précédent.
        Catalog.products.filter { it.id != product.id }.take(2).forEach { other ->
            TextButton(onClick = { onProductClick(other) }) { Text("→ ${other.name}") }
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// Données d'exemple (dans une vraie appli, elles viendraient d'un serveur).
//
// 💡 Bonne pratique : on met seulement l'IDENTIFIANT dans la clé (« p1 »),
// pas l'objet Product entier. L'écran retrouve ensuite le produit avec cet id.
// ─────────────────────────────────────────────────────────────────────────────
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
        Product("p2", "Clavier mécanique", "119 €", promo = false, description = "Touches tactiles, rétroéclairage."),
        Product("p3", "Souris sans fil", "39 €", promo = false, description = "Légère et précise."),
        Product("p4", "Écran 27 pouces", "299 €", promo = true, description = "Image très nette, 165 Hz."),
        Product("p5", "Webcam 4K", "149 €", promo = false, description = "Mise au point automatique et micro intégré."),
    )

    fun find(id: String): Product? = products.firstOrNull { it.id == id }
}
