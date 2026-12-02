package fr.exemple.nav3.premierecran

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme

/**
 * Point d'entrée de l'application : Android crée cette Activity au lancement.
 *
 * Elle ne fait presque rien : elle affiche la fonction App(), qui se trouve dans App.kt.
 * C'est dans App.kt que se trouve toute la navigation.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge() // l'appli dessine aussi derrière la barre d'état
        setContent {       // « à partir d'ici, l'écran est décrit en Compose »
            MaterialTheme { // couleurs et typographie Material 3 par défaut
                App()
            }
        }
    }
}
