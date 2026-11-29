package fr.exemple.nav3.operations

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation3.runtime.NavKey

/**
 * Regroupe les opérations de navigation courantes.
 * Il travaille sur une simple MutableList : facile à tester sans Android.
 */
class Navigator(private val backStack: MutableList<NavKey>) {

    /** Ouvre un écran, sauf s'il est déjà au sommet (équivalent de launchSingleTop). */
    fun goTo(key: NavKey) {
        if (backStack.lastOrNull() != key) backStack.add(key)
    }

    /** Revient en arrière. Renvoie false si la pile était vide. */
    fun goBack(): Boolean = backStack.removeLastOrNull() != null

    /** Remplace l'écran courant (il disparaît de l'historique). */
    fun replace(key: NavKey) {
        if (backStack.isEmpty()) backStack.add(key) else backStack[backStack.lastIndex] = key
    }

    /** Revient jusqu'à [key]. Avec inclusive = true, [key] est aussi retiré. */
    fun popUpTo(key: NavKey, inclusive: Boolean = false) {
        val index = backStack.lastIndexOf(key)
        if (index == -1) return
        val keepUntil = if (inclusive) index else index + 1
        while (backStack.size > keepUntil) backStack.removeAt(backStack.lastIndex)
    }

    /** Vide la pile et repart de [keys] (ex. après connexion / déconnexion). */
    fun resetTo(vararg keys: NavKey) {
        backStack.clear()
        backStack.addAll(keys)
    }
}

@Composable
fun rememberNavigator(backStack: MutableList<NavKey>): Navigator =
    remember(backStack) { Navigator(backStack) }
