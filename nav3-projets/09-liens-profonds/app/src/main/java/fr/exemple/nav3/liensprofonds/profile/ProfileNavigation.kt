package fr.exemple.nav3.liensprofonds.profile

import androidx.compose.material3.Text
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import fr.exemple.nav3.liensprofonds.AppScreen
import fr.exemple.nav3.liensprofonds.navigation.Navigator
import kotlinx.serialization.Serializable

@Serializable
data object Profile : NavKey

fun EntryProviderScope<NavKey>.profileEntries(navigator: Navigator) {
    entry<Profile> {
        AppScreen("Profil", navigator.stack, onBack = { navigator.goBack() }) {
            Text("Camille Martin")
        }
    }
}
