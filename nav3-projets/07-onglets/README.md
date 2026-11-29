# 07-onglets — Barre d'onglets avec une pile par onglet

Projet d'exemple de la **section 10** du tutoriel *Navigation 3 pour Compose*.

## Ce que montre ce projet

- Une `NavBackStack` sauvegardée par onglet
- Afficher `pile Accueil + pile de l'onglet courant`
- Retour depuis la racine d'un onglet → onglet Accueil
- Re-toucher l'onglet actif → retour à sa racine
- Regrouper les entrées dans une extension `EntryProviderScope<NavKey>.appEntries()`

## Lancer

1. Ouvrez ce dossier dans Android Studio (*File › Open*).
2. Laissez Gradle se synchroniser.
3. Lancez la configuration `app` sur un émulateur ou un appareil (Android 6.0 / API 23 minimum).

En ligne de commande : `./gradlew installDebug`

## À observer

Ouvrez un résultat de recherche, passez sur Profil, revenez sur Recherche : vous retrouvez votre résultat.

## Fichiers principaux

Package `fr.exemple.nav3.onglets` dans `app/src/main/java/` :

- `MainActivity.kt`
- `Common.kt (écran commun + affichage de la pile)`
- `App.kt`
