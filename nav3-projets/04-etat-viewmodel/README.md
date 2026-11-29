# 04-etat-viewmodel — État des écrans et ViewModel par entrée

Projet d'exemple de la **section 7** du tutoriel *Navigation 3 pour Compose*.

## Ce que montre ce projet

- `rememberSaveableStateHolderNavEntryDecorator()` : texte saisi et défilement conservés
- `rememberViewModelStoreNavEntryDecorator()` : un ViewModel par entrée de la pile
- Initialiser un ViewModel avec la clé : `viewModel { NoteDetailViewModel(key.noteId) }`
- Le ViewModel est détruit (`onCleared`) quand l'entrée quitte la pile

## Lancer

1. Ouvrez ce dossier dans Android Studio (*File › Open*).
2. Laissez Gradle se synchroniser.
3. Lancez la configuration `app` sur un émulateur ou un appareil (Android 6.0 / API 23 minimum).

En ligne de commande : `./gradlew installDebug`

## À observer

Les compteurs « créés / détruits » sur la liste montrent le cycle de vie. Logcat : filtre `Nav3`.

## Fichiers principaux

Package `fr.exemple.nav3.etat` dans `app/src/main/java/` :

- `MainActivity.kt`
- `Common.kt (écran commun + affichage de la pile)`
- `App.kt`
