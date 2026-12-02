package fr.exemple.nav3.liensprofonds

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

/**
 * Ici, MainActivity fait un peu plus que d'habitude : elle récupère le LIEN qui a
 * ouvert l'appli (intent.data) et le transmet à App().
 */
class MainActivity : ComponentActivity() {

    /** Lien reçu alors que l'activité tourne déjà (launchMode="singleTop"). */
    private var pendingDeepLink by mutableStateOf<Uri?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val initialUri = intent?.data
        setContent {
            MaterialTheme {
                App(
                    initialUri = initialUri,
                    pendingDeepLink = pendingDeepLink,
                    onDeepLinkConsumed = { pendingDeepLink = null },
                )
            }
        }
    }

    // Appelé quand un lien est ouvert alors que l'appli est DÉJÀ lancée
    // (grâce à launchMode="singleTop" dans le manifeste).
    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        pendingDeepLink = intent.data
    }
}
