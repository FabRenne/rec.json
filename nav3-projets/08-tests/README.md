# 08-tests — Tester la navigation

Projet d'exemple de la **section 11** du tutoriel *Navigation 3 pour Compose*.

## Ce que montre ce projet

- Tests unitaires JVM du `Navigator` (aucun émulateur) : `./gradlew test`
- Tests d'interface Compose + bouton retour Espresso : `./gradlew connectedAndroidTest`

## Lancer

1. Ouvrez ce dossier dans Android Studio (*File › Open*).
2. Laissez Gradle se synchroniser.
3. Lancez la configuration `app` sur un émulateur ou un appareil (Android 6.0 / API 23 minimum).

En ligne de commande : `./gradlew installDebug`

## À observer

Les tests unitaires s'exécutent en quelques secondes : la pile n'est qu'une liste.

## Fichiers principaux

Package `fr.exemple.nav3.tests` dans `app/src/main/java/` :

- `MainActivity.kt`
- `Common.kt (écran commun + affichage de la pile)`
- `App.kt`
- `Navigator.kt`
