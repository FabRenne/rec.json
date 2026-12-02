package fr.exemple.nav3.operations

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation3.runtime.NavKey

/**
 * Le « Navigator » est une petite classe À NOUS (elle ne fait pas partie de Navigation 3).
 *
 * Pourquoi ? Pour donner des noms clairs aux opérations qu'on fait souvent sur la pile,
 * et ne pas répéter le même code partout.
 *
 * Il travaille sur une simple liste (MutableList) : on peut donc le tester très
 * facilement, sans téléphone ni émulateur (voir le projet 08).
 */
class Navigator(private val backStack: MutableList<NavKey>) {

    /**
     * Ouvre un écran.
     * Si cet écran est DÉJÀ affiché, on ne fait rien : ça évite d'ouvrir deux fois
     * le même écran quand l'utilisateur double-clique sur un bouton.
     *
     *   [Home]           goTo(Cart) → [Home, Cart]
     *   [Home, Cart]     goTo(Cart) → [Home, Cart]   (inchangé)
     */
    fun goTo(key: NavKey) {
        if (backStack.lastOrNull() != key) backStack.add(key)
    }

    /**
     * Revient en arrière. Renvoie false s'il n'y avait plus rien à retirer.
     *
     *   [Home, Cart] → [Home]
     */
    fun goBack(): Boolean = backStack.removeLastOrNull() != null

    /**
     * Remplace l'écran affiché par un autre : l'ancien disparaît de l'historique.
     * Utile après une connexion : on ne veut pas que « retour » ramène au formulaire.
     *
     *   [Login] replace(Home) → [Home]
     */
    fun replace(key: NavKey) {
        if (backStack.isEmpty()) backStack.add(key) else backStack[backStack.lastIndex] = key
    }

    /**
     * Revient en arrière JUSQU'À un écran donné, en retirant tout ce qu'il y a au-dessus.
     * Avec inclusive = true, l'écran visé est retiré lui aussi.
     *
     *   [Home, Cart, Address, Payment] popUpTo(Cart) → [Home, Cart]
     */
    fun popUpTo(key: NavKey, inclusive: Boolean = false) {
        val index = backStack.lastIndexOf(key)   // position de l'écran visé (-1 si absent)
        if (index == -1) return                  // absent : on ne touche à rien
        val keepUntil = if (inclusive) index else index + 1
        while (backStack.size > keepUntil) backStack.removeAt(backStack.lastIndex)
    }

    /**
     * Vide complètement la pile et recommence avec les écrans donnés.
     * Utile à la déconnexion : l'utilisateur ne doit plus pouvoir revenir en arrière.
     *
     *   [Home, Cart] resetTo(Login) → [Login]
     */
    fun resetTo(vararg keys: NavKey) {
        backStack.clear()
        backStack.addAll(keys)
    }
}

/** Crée le Navigator une seule fois (grâce à remember) et le réutilise ensuite. */
@Composable
fun rememberNavigator(backStack: MutableList<NavKey>): Navigator =
    remember(backStack) { Navigator(backStack) }
