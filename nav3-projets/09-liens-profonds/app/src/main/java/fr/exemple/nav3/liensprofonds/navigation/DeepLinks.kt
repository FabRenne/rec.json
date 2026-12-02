package fr.exemple.nav3.liensprofonds.navigation

import android.net.Uri
import androidx.navigation3.runtime.NavKey
import fr.exemple.nav3.liensprofonds.cart.Cart
import fr.exemple.nav3.liensprofonds.catalog.ProductDetail
import fr.exemple.nav3.liensprofonds.catalog.ProductList
import fr.exemple.nav3.liensprofonds.home.Home
import fr.exemple.nav3.liensprofonds.profile.Profile

/**
 * Transforme un lien en pile d'écrans.
 *
 * Point important : on construit une pile COMPLÈTE, pas seulement l'écran visé.
 * Pour « produit/p2 », on renvoie [Home, ProductList, ProductDetail("p2")] :
 * ainsi, le bouton retour mène au catalogue puis à l'accueil, comme si
 * l'utilisateur y était allé lui-même.
 *
 * Un lien se découpe en morceaux :
 *   nav3demo://produit/p2  → schéma = « nav3demo », morceaux = [produit, p2]
 *
 * Formats acceptés :
 *   nav3demo://produit/p2        https://exemple.com/produit/p2
 *   nav3demo://catalogue         https://exemple.com/catalogue
 *   nav3demo://panier            https://exemple.com/panier
 *   nav3demo://profil            https://exemple.com/profil
 */
fun backStackFromUri(uri: Uri?): List<NavKey> {
    if (uri == null) return listOf(Home)
    // Avec le schéma personnalisé, le premier segment est l'« hôte » de l'URI.
    val segments = when (uri.scheme) {
        "nav3demo" -> listOfNotNull(uri.host) + uri.pathSegments
        else -> uri.pathSegments
    }
    return when (segments.firstOrNull()) {
        "produit" -> {
            val id = segments.getOrNull(1) ?: return listOf(Home, ProductList)
            listOf(Home, ProductList, ProductDetail(id))
        }
        "catalogue" -> listOf(Home, ProductList)
        "panier" -> listOf(Home, Cart)
        "profil" -> listOf(Home, Profile)
        else -> listOf(Home)
    }
}
