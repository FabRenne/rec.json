# 01-premier-ecran — Premier écran : clés, pile et NavDisplay

Projet d'exemple de la **section 4** du tutoriel *Navigation 3 pour Compose*.

## Ce que montre ce projet

- Déclarer des clés `@Serializable` qui implémentent `NavKey`
- Créer la pile avec `rememberNavBackStack(Home)`
- Afficher la pile avec `NavDisplay` et le DSL `entryProvider { entry<…> { } }`
- Naviguer avec `backStack.add(…)` et revenir avec `backStack.removeLastOrNull()`

## Lancer

1. Ouvrez ce dossier dans Android Studio (*File › Open*).
2. Laissez Gradle se synchroniser.
3. Lancez la configuration `app` sur un émulateur ou un appareil (Android 6.0 / API 23 minimum).

En ligne de commande : `./gradlew installDebug`

## À observer

La barre du bas affiche la pile en temps réel. Tournez l'écran : la pile est conservée.

## Fichiers principaux

Package `fr.exemple.nav3.premierecran` dans `app/src/main/java/` :

- `MainActivity.kt`
- `Common.kt (écran commun + affichage de la pile)`
- `App.kt`
