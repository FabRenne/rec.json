package fr.exemple.nav3.liensprofonds

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp

/**
 * ⚠️ Ce fichier ne contient PAS de navigation : c'est juste un « gabarit » d'écran
 * réutilisé par tous les exemples, pour que le code de navigation reste court.
 *
 * Il affiche :
 *  - en haut : une barre avec un titre et, si [onBack] n'est pas null, une flèche retour ;
 *  - au milieu : le contenu de l'écran ([content]) ;
 *  - en bas : l'état actuel de la pile ([stack]), pour VOIR la navigation en direct.
 *
 * Exemple d'utilisation :
 *     AppScreen(title = "Accueil", stack = backStack) {
 *         Text("Bonjour")
 *     }
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppScreen(
    title: String,
    stack: List<Any>? = null,
    onBack: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title) },
                navigationIcon = {
                    if (onBack != null) {
                        IconButton(onClick = onBack) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Retour")
                        }
                    }
                },
            )
        },
        bottomBar = {
            if (stack != null) {
                Surface(tonalElevation = 3.dp) {
                    // Exemple d'affichage : « Pile : Home › Settings »
                    Text(
                        text = "Pile : " + stack.joinToString(" › "),
                        modifier = Modifier
                            .fillMaxWidth()
                            .navigationBarsPadding()
                            .padding(12.dp),
                        style = MaterialTheme.typography.bodySmall,
                        fontFamily = FontFamily.Monospace,
                    )
                }
            }
        },
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            content = content,
        )
    }
}
