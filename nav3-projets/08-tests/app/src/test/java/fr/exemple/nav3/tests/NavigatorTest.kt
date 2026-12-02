package fr.exemple.nav3.tests

import androidx.navigation3.runtime.NavKey
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * TESTS UNITAIRES : ils tournent sur votre ordinateur, sans émulateur, en 1 seconde.
 *
 * Pour les lancer dans Android Studio : clic droit sur ce fichier › Run 'NavigatorTest'.
 * En ligne de commande : ./gradlew test
 *
 * Chaque test suit le même schéma, appelé « Préparer / Agir / Vérifier » :
 *   1. Préparer : on crée une pile de départ ;
 *   2. Agir     : on appelle une méthode du Navigator ;
 *   3. Vérifier : assertEquals(attendu, obtenu) échoue si les deux sont différents.
 *
 * C'est possible parce que, avec Navigation 3, la pile n'est qu'une simple liste !
 */
class NavigatorTest {

    private fun stackOf(vararg keys: NavKey) = mutableListOf(*keys)

    @Test // ← cette annotation indique à JUnit que la fonction est un test
    fun goTo_ajoute_l_ecran_au_sommet() {
        val stack = stackOf(Home)                     // 1. Préparer
        Navigator(stack).goTo(Settings)               // 2. Agir
        assertEquals(listOf(Home, Settings), stack)   // 3. Vérifier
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
