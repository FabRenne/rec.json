// Ce fichier dit à Gradle (l'outil de construction) OÙ télécharger les
// bibliothèques et QUELS modules composent le projet. Vous n'avez pas à y toucher.

pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()       // bibliothèques Android (dont Navigation 3)
        mavenCentral() // autres bibliothèques (dont kotlinx.serialization)
    }
}

rootProject.name = "03-operations-navigation"
include(":app") // le projet contient un seul module : « app »
