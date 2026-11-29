package fr.exemple.nav3.tests

import androidx.navigation3.runtime.NavKey
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Tests locaux (JVM) : la pile est une simple liste, aucun émulateur n'est nécessaire.
 * Lancement : ./gradlew test
 */
class NavigatorTest {

    private fun stackOf(vararg keys: NavKey) = mutableListOf(*keys)

    @Test
    fun goTo_ajoute_l_ecran_au_sommet() {
        val stack = stackOf(Home)
        Navigator(stack).goTo(Settings)
        assertEquals(listOf(Home, Settings), stack)
    }

    @Test
    fun goTo_n_empile_pas_deux_fois_le_meme_ecran() {
        val stack = stackOf(Home)
        Navigator(stack).apply {
            goTo(Settings)
            goTo(Settings)
        }
        assertEquals(2, stack.size)
    }

    @Test
    fun goBack_retire_le_sommet_et_signale_une_pile_vide() {
        val stack = stackOf(Home, Settings)
        val navigator = Navigator(stack)
        assertTrue(navigator.goBack())
        assertTrue(navigator.goBack())
        assertFalse(navigator.goBack())
        assertTrue(stack.isEmpty())
    }

    @Test
    fun popUpTo_retire_les_ecrans_du_tunnel() {
        val stack = stackOf(Home, Cart, Address, Payment)
        Navigator(stack).popUpTo(Cart)
        assertEquals(listOf(Home, Cart), stack)
    }

    @Test
    fun popUpTo_inclusive_retire_aussi_la_cible() {
        val stack = stackOf(Home, Cart, Address, Payment)
        Navigator(stack).popUpTo(Cart, inclusive = true)
        assertEquals(listOf<NavKey>(Home), stack)
    }

    @Test
    fun popUpTo_une_cle_absente_ne_change_rien() {
        val stack = stackOf(Home, Cart)
        Navigator(stack).popUpTo(Settings)
        assertEquals(listOf(Home, Cart), stack)
    }

    @Test
    fun replace_remplace_l_ecran_courant() {
        val stack = stackOf(Home, Cart)
        Navigator(stack).replace(Settings)
        assertEquals(listOf(Home, Settings), stack)
    }

    @Test
    fun resetTo_vide_puis_reconstruit_la_pile() {
        val stack = stackOf(Home, Cart, Address)
        Navigator(stack).resetTo(Home, Settings)
        assertEquals(listOf(Home, Settings), stack)
    }
}
