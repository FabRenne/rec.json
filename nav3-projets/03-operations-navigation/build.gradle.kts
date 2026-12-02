// Fichier de build « racine » : il déclare les plugins utilisés par le module app,
// sans les appliquer ici (« apply false »). Vous n'avez pas à y toucher.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.kotlin.serialization) apply false
}
