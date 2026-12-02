// ─────────────────────────────────────────────────────────────────────────────
// Fichier de build du module « app » : c'est ici qu'on ajoute les bibliothèques.
// ─────────────────────────────────────────────────────────────────────────────

plugins {
    alias(libs.plugins.android.application)  // c'est une application Android
    alias(libs.plugins.kotlin.android)       // écrite en Kotlin
    alias(libs.plugins.kotlin.compose)       // avec Jetpack Compose
    alias(libs.plugins.kotlin.serialization) // ★ nécessaire pour @Serializable (clés de navigation)
}

android {
    namespace = "fr.exemple.nav3.tests"
    compileSdk = 36

    defaultConfig {
        applicationId = "fr.exemple.nav3.tests" // identifiant unique de l'appli sur le téléphone
        minSdk = 23             // fonctionne à partir d'Android 6.0
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        compose = true // active Jetpack Compose
    }
}

kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
    }
}

dependencies {
    // Jetpack Compose (l'interface)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.material.icons.core)

    // ★ Navigation 3
    implementation(libs.androidx.navigation3.runtime) // la pile, les clés, les entrées
    implementation(libs.androidx.navigation3.ui)      // NavDisplay (l'affichage)
    implementation(libs.kotlinx.serialization.core)   // pour sauvegarder la pile

    // Tests unitaires (sur l'ordinateur)
    testImplementation(libs.junit)
    // Tests d'interface (sur émulateur)
    androidTestImplementation(libs.androidx.test.ext.junit)
    androidTestImplementation(libs.androidx.test.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}
