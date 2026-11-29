# 03-operations-navigation — Opérations de navigation (Navigator)

Projet d'exemple de la **section 6** du tutoriel *Navigation 3 pour Compose*.

## Ce que montre ce projet

- Centraliser les opérations dans une classe `Navigator`
- `goTo` (single top), `goBack`, `replace`, `popUpTo`, `resetTo`
- Écran de connexion remplacé (`replace`) et déconnexion (`resetTo`)
- Tunnel de commande abandonné (`popUpTo(Cart)`) ou validé (`popUpTo(Home)` puis `goTo(Confirmation)`)

## Lancer

1. Ouvrez ce dossier dans Android Studio (*File › Open*).
2. Laissez Gradle se synchroniser.
3. Lancez la configuration `app` sur un émulateur ou un appareil (Android 6.0 / API 23 minimum).

En ligne de commande : `./gradlew installDebug`

## À observer

Suivez la pile en bas de l'écran à chaque bouton, puis testez le bouton retour système.

## Fichiers principaux

Package `fr.exemple.nav3.operations` dans `app/src/main/java/` :

- `MainActivity.kt`
- `Common.kt (écran commun + affichage de la pile)`
- `App.kt`
- `Navigator.kt`
