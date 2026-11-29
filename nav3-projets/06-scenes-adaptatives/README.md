# 06-scenes-adaptatives — Scènes adaptatives : liste-détail et dialogue

Projet d'exemple de la **section 9** du tutoriel *Navigation 3 pour Compose*.

## Ce que montre ce projet

- `rememberListDetailSceneStrategy()` (Material 3 Adaptive)
- Marquer les entrées avec `ListDetailSceneStrategy.listPane()` / `detailPane()`
- Afficher une entrée en boîte de dialogue avec `DialogSceneStrategy.dialog()`
- Combiner les stratégies avec `then`

## Lancer

1. Ouvrez ce dossier dans Android Studio (*File › Open*).
2. Laissez Gradle se synchroniser.
3. Lancez la configuration `app` sur un émulateur ou un appareil (Android 6.0 / API 23 minimum).

En ligne de commande : `./gradlew installDebug`

## À observer

Lancez sur un émulateur tablette ou pliable (ou un téléphone en paysage) : liste et détail s'affichent côte à côte, avec la même pile.

## Fichiers principaux

Package `fr.exemple.nav3.scenes` dans `app/src/main/java/` :

- `MainActivity.kt`
- `Common.kt (écran commun + affichage de la pile)`
- `App.kt`
