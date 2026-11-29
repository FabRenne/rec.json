package fr.exemple.nav3.tests

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.espresso.Espresso
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Tests d'interface (émulateur ou appareil) : ./gradlew connectedAndroidTest
 */
@RunWith(AndroidJUnit4::class)
class AppUiTest {

    @get:Rule
    val compose = createAndroidComposeRule<MainActivity>()

    @Test
    fun ouvrir_puis_fermer_les_parametres() {
        compose.onNodeWithText("Ouvrir les paramètres").performClick()
        compose.onNodeWithText("Paramètres").assertIsDisplayed()

        Espresso.pressBack()
        compose.onNodeWithText("Accueil").assertIsDisplayed()
    }

    @Test
    fun abandonner_le_paiement_revient_au_panier() {
        compose.onNodeWithText("Voir le panier").performClick()
        compose.onNodeWithText("Commander").performClick()
        compose.onNodeWithText("Continuer").performClick()
        compose.onNodeWithText("Abandonner").performClick()

        compose.onNodeWithText("Panier").assertIsDisplayed()
        compose.onNodeWithText("Pile : Home › Cart").assertIsDisplayed()
    }
}
