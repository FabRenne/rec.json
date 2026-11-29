# Navigation 3 pour Compose — projets d'exemple

Ce sont les projets qui accompagnent le tutoriel `tuto-navigation3-compose.html`. Chaque dossier est un
**projet Android Studio autonome**, consacré à **un seul sujet**.

| Projet | Section du tuto | Sujet |
|---|---|---|
| `01-premier-ecran` | 4 | Premier écran : clés, pile et NavDisplay |
| `02-arguments` | 5 | Passer des arguments |
| `03-operations-navigation` | 6 | Opérations de navigation (Navigator) |
| `04-etat-viewmodel` | 7 | État des écrans et ViewModel par entrée |
| `05-animations` | 8 | Animations de transition |
| `06-scenes-adaptatives` | 9 | Scènes adaptatives : liste-détail et dialogue |
| `07-onglets` | 10 | Barre d'onglets avec une pile par onglet |
| `08-tests` | 11 | Tester la navigation |
| `09-migration-deeplinks` | 12 | Migration depuis Nav 2 : modularisation et deep links |

## Prérequis

- Android Studio récent (Narwhal ou plus).
- JDK 17 ou plus (celui d'Android Studio convient).
- Android SDK 36.

## Versions utilisées

Elles sont définies dans `gradle/libs.versions.toml` (identique dans chaque projet) :

| Composant | Version |
|---|---|
| Gradle | 8.14.3 |
| Android Gradle Plugin | 8.12.0 |
| Kotlin | 2.2.21 |
| androidx.navigation3 | 1.0.0 |
| lifecycle-viewmodel-navigation3 | 2.10.0 |
| adaptive-navigation3 | 1.3.0 |
| Compose BOM | 2025.09.00 |

Vous pouvez les mettre à jour, par exemple avec l'assistant *Project Structure › Suggestions* d'Android Studio.
Navigation 3 continue d'évoluer : en cas d'erreur de compilation après une mise à jour, consultez les notes de version
sur developer.android.com.

## Structure commune

```
NN-sujet/
├── settings.gradle.kts
├── build.gradle.kts
├── gradle/libs.versions.toml
├── gradlew, gradlew.bat, gradle/wrapper/
└── app/
    ├── build.gradle.kts
    └── src/main/
        ├── AndroidManifest.xml
        └── java/fr/exemple/nav3/<sujet>/
            ├── MainActivity.kt
            ├── Common.kt      ← écran commun (barre de titre + pile affichée en bas)
            └── App.kt         ← le code Navigation 3 du sujet
```
