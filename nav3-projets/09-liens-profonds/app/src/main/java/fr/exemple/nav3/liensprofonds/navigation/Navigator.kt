package fr.exemple.nav3.liensprofonds.navigation

import androidx.navigation3.runtime.NavKey

/** Version simplifiée du Navigator du projet 03. */
class Navigator(private val backStack: MutableList<NavKey>) {
    /** La pile en lecture seule (pour l'afficher en bas des écrans). */
    val stack: List<NavKey> get() = backStack

    fun goTo(key: NavKey) {
        if (backStack.lastOrNull() != key) backStack.add(key)
    }

    fun goBack() {
        backStack.removeLastOrNull()
    }

    fun resetTo(keys: List<NavKey>) {
        backStack.clear()
        backStack.addAll(keys)
    }
}
