package fr.exemple.nav3.migration.navigation

import androidx.navigation3.runtime.NavKey

class Navigator(private val backStack: MutableList<NavKey>) {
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
