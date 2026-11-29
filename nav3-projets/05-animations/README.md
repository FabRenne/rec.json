# 05-animations — Animations de transition

Projet d'exemple de la **section 8** du tutoriel *Navigation 3 pour Compose*.

## Ce que montre ce projet

- Transitions globales : `transitionSpec` et `popTransitionSpec` sur `NavDisplay`
- Transitions propres à un écran via `metadata = NavDisplay.transitionSpec { … }`
- Fondu, zoom, glissement horizontal et vertical
- Retour prédictif activé par `android:enableOnBackInvokedCallback="true"`

## Lancer

1. Ouvrez ce dossier dans Android Studio (*File › Open*).
2. Laissez Gradle se synchroniser.
3. Lancez la configuration `app` sur un émulateur ou un appareil (Android 6.0 / API 23 minimum).

En ligne de commande : `./gradlew installDebug`

## À observer

Comparez les quatre écrans ; sur Android 14+, faites le geste retour lentement pour voir l'aperçu.

## Fichiers principaux

Package `fr.exemple.nav3.animations` dans `app/src/main/java/` :

- `MainActivity.kt`
- `Common.kt (écran commun + affichage de la pile)`
- `App.kt`
