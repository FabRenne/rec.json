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

/*
 * ═══════════════════════════════════════════════════════════════════════════
 *  PROJET 06 — Plusieurs écrans visibles en même temps (les « scènes »)
 * ═══════════════════════════════════════════════════════════════════════════
 *
 *  Jusqu'ici, on voyait toujours UN seul écran : le dernier de la pile.
 *
 *  Sur une tablette, c'est dommage : il y a de la place pour afficher la liste
 *  des messages À GAUCHE et le message ouvert À DROITE.
 *
 *  Une « stratégie de scène » (SceneStrategy) regarde les derniers éléments de la
 *  pile et décide combien en afficher, et comment les disposer.
 *
 *     Pile = [Inbox, MessageDetail("3")]
 *     Téléphone → on voit seulement le message 3
 *     Tablette  → on voit la boîte de réception ET le message 3, côte à côte
 *
 *  La pile est la même ! Seul l'affichage change.
 *
 *  🧪 Pour tester : lancez l'appli sur un émulateur « Tablet » ou « Foldable »,
 *     ou tournez un téléphone en mode paysage.
 */

@Serializable data object Inbox : NavKey
@Serializable data class MessageDetail(val id: String) : NavKey
@Serializable data class ConfirmDelete(val id: String) : NavKey

data class Message(val id: String, val from: String, val subject: String, val body: String)

// @OptIn : cette API Material 3 est encore marquée « expérimentale » ; on accepte de l'utiliser.
@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun App() {
    val backStack = rememberNavBackStack(Inbox)

    // Les messages, dans une liste observable : si on en supprime un, l'écran se met à jour.
    val messages = remember { mutableStateListOf(*SampleMessages.toTypedArray()) }

    // ★ Stratégie 1 : liste à gauche + détail à droite, quand l'écran est assez large.
    val listDetailStrategy = rememberListDetailSceneStrategy<NavKey>()
    // ★ Stratégie 2 : afficher un écran sous forme de boîte de dialogue, par-dessus le précédent.
    val dialogStrategy = remember { DialogSceneStrategy<NavKey>() }

    // Le message actuellement ouvert (pour le surligner dans la liste).
    val selectedId = (backStack.lastOrNull { it is MessageDetail } as? MessageDetail)?.id

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },

        // « then » = « essaie d'abord la stratégie dialogue, sinon la stratégie liste-détail ».
        // Si aucune ne s'applique, un seul écran est affiché (comportement normal).
        sceneStrategy = dialogStrategy then listDetailStrategy,

        entryProvider = entryProvider {

            // On ÉTIQUETTE chaque écran avec son rôle grâce à « metadata » :
            //   listPane()   → « je suis la liste »
            //   detailPane() → « je suis le détail »
            entry<Inbox>(
                metadata = ListDetailSceneStrategy.listPane(
                    // Ce qui s'affiche à droite sur tablette quand aucun message n'est ouvert.
                    detailPlaceholder = { Placeholder() },
                ),
            ) {
                InboxScreen(
                    messages = messages,
                    selectedId = selectedId,
                    onOpen = { id ->
                        // On ne veut qu'UN message ouvert à la fois :
                        // on retire l'ancien détail avant d'ajouter le nouveau.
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
                        // Ouvrir la confirmation = ajouter une clé à la pile, comme d'habitude !
                        OutlinedButton(onClick = { backStack.add(ConfirmDelete(message.id)) }) { Text("Supprimer…") }
                    }
                }
            }

            // dialog() → cet écran s'affiche dans une boîte de dialogue.
            // Le bouton retour la ferme, car c'est un élément normal de la pile.
            entry<ConfirmDelete>(metadata = DialogSceneStrategy.dialog()) { key ->
                // La stratégie met déjà ce contenu dans une fenêtre de dialogue :
                // on dessine juste l'intérieur (pas besoin d'AlertDialog).
                Surface(shape = MaterialTheme.shapes.extraLarge, tonalElevation = 6.dp) {
                    Column(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        Text("Supprimer ce message ?", style = MaterialTheme.typography.headlineSmall)
                        Text("Cette boîte de dialogue est un élément de la pile, comme un écran.")
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            TextButton(onClick = { backStack.removeLastOrNull() }) { Text("Annuler") }
                            Button(onClick = {
                                messages.removeAll { it.id == key.id }
                                // On retire la confirmation ET le détail du message supprimé.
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
    Message("3", "Chloé", "Navigation 3 🚀", "Tu as testé l'affichage liste-détail sur la tablette ?"),
    Message("4", "David", "Facture", "Voici la facture du mois de novembre."),
    Message("5", "Emma", "Anniversaire", "Samedi 20 h chez moi, n'oublie pas le gâteau !"),
)
