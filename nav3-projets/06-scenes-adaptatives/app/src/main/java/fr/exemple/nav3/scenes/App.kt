package fr.exemple.nav3.scenes

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.navigation3.ListDetailSceneStrategy
import androidx.compose.material3.adaptive.navigation3.rememberListDetailSceneStrategy
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.scene.DialogSceneStrategy
import androidx.navigation3.ui.NavDisplay
import kotlinx.serialization.Serializable

@Serializable data object Inbox : NavKey
@Serializable data class MessageDetail(val id: String) : NavKey
@Serializable data class ConfirmDelete(val id: String) : NavKey

data class Message(val id: String, val from: String, val subject: String, val body: String)

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun App() {
    val backStack = rememberNavBackStack(Inbox)
    val messages = remember { mutableStateListOf(*SampleMessages.toTypedArray()) }

    // Stratégie liste-détail : 1 volet sur téléphone, 2 volets sur tablette / pliable / paysage large.
    val listDetailStrategy = rememberListDetailSceneStrategy<NavKey>()
    // Stratégie boîte de dialogue : affiche l'entrée marquée dialog() au-dessus de la scène précédente.
    val dialogStrategy = remember { DialogSceneStrategy<NavKey>() }

    val selectedId = (backStack.lastOrNull { it is MessageDetail } as? MessageDetail)?.id

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        // Les stratégies sont essayées dans l'ordre ; à défaut, un seul volet est affiché.
        sceneStrategy = dialogStrategy then listDetailStrategy,
        entryProvider = entryProvider {
            entry<Inbox>(
                metadata = ListDetailSceneStrategy.listPane(
                    detailPlaceholder = { Placeholder() },
                ),
            ) {
                InboxScreen(
                    messages = messages,
                    selectedId = selectedId,
                    onOpen = { id ->
                        // On remplace le détail affiché au lieu d'empiler les messages.
                        backStack.removeAll { it is MessageDetail || it is ConfirmDelete }
                        backStack.add(MessageDetail(id))
                    },
                )
            }
            entry<MessageDetail>(metadata = ListDetailSceneStrategy.detailPane()) { key ->
                val message = messages.firstOrNull { it.id == key.id }
                AppScreen(message?.subject ?: "Message supprimé", onBack = { backStack.removeLastOrNull() }) {
                    if (message != null) {
                        Text("De : ${message.from}", style = MaterialTheme.typography.labelLarge)
                        Text(message.body)
                        OutlinedButton(onClick = { backStack.add(ConfirmDelete(message.id)) }) { Text("Supprimer…") }
                    }
                }
            }
            entry<ConfirmDelete>(metadata = DialogSceneStrategy.dialog()) { key ->
                // Le contenu est déjà placé dans une Dialog par la stratégie : pas d'AlertDialog ici.
                Surface(shape = MaterialTheme.shapes.extraLarge, tonalElevation = 6.dp) {
                    Column(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        Text("Supprimer ce message ?", style = MaterialTheme.typography.headlineSmall)
                        Text("Cette entrée de la pile est affichée par DialogSceneStrategy.")
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            TextButton(onClick = { backStack.removeLastOrNull() }) { Text("Annuler") }
                            Button(onClick = {
                                messages.removeAll { it.id == key.id }
                                backStack.removeAll { it == key || it == MessageDetail(key.id) }
                            }) { Text("Supprimer") }
                        }
                    }
                }
            }
        },
    )
}

@Composable
fun InboxScreen(messages: List<Message>, selectedId: String?, onOpen: (String) -> Unit) {
    AppScreen("Boîte de réception") {
        if (messages.isEmpty()) Text("Aucun message.")
        LazyColumn {
            items(messages, key = { it.id }) { message ->
                ListItem(
                    headlineContent = { Text(message.subject) },
                    supportingContent = { Text(message.from) },
                    colors = if (message.id == selectedId) {
                        ListItemDefaults.colors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
                    } else {
                        ListItemDefaults.colors()
                    },
                    modifier = Modifier.clickable { onOpen(message.id) },
                )
                HorizontalDivider()
            }
        }
    }
}

@Composable
fun Placeholder() {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("Sélectionnez un message", style = MaterialTheme.typography.titleMedium)
    }
}

val SampleMessages = listOf(
    Message("1", "Alice", "Réunion de lundi", "On décale la réunion à 10 h, ça te va ?"),
    Message("2", "Bruno", "Photos des vacances", "Je t'envoie le lien de l'album ce soir."),
    Message("3", "Chloé", "Nav 3 🚀", "Tu as testé les scènes liste-détail sur la tablette ?"),
    Message("4", "David", "Facture", "Voici la facture du mois de novembre."),
    Message("5", "Emma", "Anniversaire", "Samedi 20 h chez moi, n'oublie pas le gâteau !"),
)
