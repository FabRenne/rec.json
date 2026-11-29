# 09-migration-deeplinks — Migration depuis Nav 2 : modularisation et deep links

Projet d'exemple de la **section 12** du tutoriel *Navigation 3 pour Compose*.

## Ce que montre ce projet

- Remplacer les graphes imbriqués par une extension `EntryProviderScope` par fonctionnalité
- Chaque fonctionnalité déclare ses propres clés
- Deep links : analyser l'URI et construire une pile complète (`backStackFromUri`)
- Gérer les liens reçus pendant que l'appli tourne (`onNewIntent` + `LaunchedEffect`)

## Lancer

1. Ouvrez ce dossier dans Android Studio (*File › Open*).
2. Laissez Gradle se synchroniser.
3. Lancez la configuration `app` sur un émulateur ou un appareil (Android 6.0 / API 23 minimum).

En ligne de commande : `./gradlew installDebug`

## À observer

Depuis un terminal :

```bash
adb shell am start -a android.intent.action.VIEW -d "nav3demo://produit/p2" fr.exemple.nav3.migration
adb shell am start -a android.intent.action.VIEW -d "https://exemple.com/panier" fr.exemple.nav3.migration
```

La pile reconstruite est `Home › ProductList › ProductDetail(p2)` : le retour remonte naturellement.

## Fichiers principaux

Package `fr.exemple.nav3.migration` dans `app/src/main/java/` :

- `MainActivity.kt`
- `Common.kt (écran commun + affichage de la pile)`
- `App.kt`
- `navigation/Navigator.kt`
- `navigation/DeepLinks.kt`
- `home/HomeNavigation.kt`
- `catalog/CatalogNavigation.kt`
- `cart/CartNavigation.kt`
- `profile/ProfileNavigation.kt`
