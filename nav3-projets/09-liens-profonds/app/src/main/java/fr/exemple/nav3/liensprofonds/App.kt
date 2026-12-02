package fr.exemple.nav3.liensprofonds

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import fr.exemple.nav3.liensprofonds.cart.cartEntries
import fr.exemple.nav3.liensprofonds.catalog.catalogEntries
import fr.exemple.nav3.liensprofonds.home.homeEntries
import fr.exemple.nav3.liensprofonds.navigation.Navigator
import fr.exemple.nav3.liensprofonds.navigation.backStackFromUri
import fr.exemple.nav3.liensprofonds.profile.profileEntries

/*
 * ═══════════════════════════════════════════════════════════════════════════
 *  PROJET 09 — Liens profonds (deep links) et organisation du code
 * ═══════════════════════════════════════════════════════════════════════════
 *
 *  1) LIEN PROFOND : un lien qui ouvre l'appli directement sur un écran précis.
 *     Exemple : un e-mail contient « nav3demo://produit/p2 » → l'appli s'ouvre
 *     sur la fiche du produit p2.
 *     Le code qui transforme un lien en pile est dans navigation/DeepLinks.kt.
 *
 *  2) ORGANISATION : quand l'appli grandit, on ne met pas tous les écrans dans un
 *     seul fichier. Chaque partie de l'appli (accueil, catalogue, panier, profil)
 *     a son dossier, avec ses clés et ses entrées.
 *
 *  Ordre de lecture conseillé :
 *    App.kt → navigation/Navigator.kt → home/ → catalog/ → navigation/DeepLinks.kt
 */

@Composable
fun App(initialUri: Uri?, pendingDeepLink: Uri?, onDeepLinkConsumed: () -> Unit) {
    // Pile initiale construite à partir du deep link de lancement (ou Accueil par défaut).
    // Après une rotation ou la mort du processus, c'est la pile sauvegardée qui est restaurée.
    val backStack = rememberNavBackStack(*backStackFromUri(initialUri).toTypedArray())
    val navigator = Navigator(backStack)

    // Deep link reçu pendant que l'appli est ouverte : on reconstruit la pile.
    LaunchedEffect(pendingDeepLink) {
        val uri = pendingDeepLink ?: return@LaunchedEffect
        navigator.resetTo(backStackFromUri(uri))
        onDeepLinkConsumed()
    }

    NavDisplay(
        backStack = backStack,
        onBack = { navigator.goBack() },
        // Plus de graphes imbriqués : chaque fonctionnalité déclare ses entrées.
        entryProvider = entryProvider {
            homeEntries(navigator)
            catalogEntries(navigator)
            cartEntries(navigator)
            profileEntries(navigator)
        },
    )
}
