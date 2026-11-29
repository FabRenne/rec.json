package fr.exemple.nav3.migration.navigation

import android.net.Uri
import androidx.navigation3.runtime.NavKey
import fr.exemple.nav3.migration.cart.Cart
import fr.exemple.nav3.migration.catalog.ProductDetail
import fr.exemple.nav3.migration.catalog.ProductList
import fr.exemple.nav3.migration.home.Home
import fr.exemple.nav3.migration.profile.Profile

/**
 * Remplace navDeepLink { } de Navigation 2 : on analyse l'URI et on construit
 * une pile COMPLÈTE, pour que le bouton retour ait un comportement naturel.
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
