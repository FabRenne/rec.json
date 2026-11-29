package fr.exemple.nav3.migration

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import fr.exemple.nav3.migration.cart.cartEntries
import fr.exemple.nav3.migration.catalog.catalogEntries
import fr.exemple.nav3.migration.home.homeEntries
import fr.exemple.nav3.migration.navigation.Navigator
import fr.exemple.nav3.migration.navigation.backStackFromUri
import fr.exemple.nav3.migration.profile.profileEntries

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
