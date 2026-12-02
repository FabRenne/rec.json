# Navigation 3 pour débutants : les projets d'exemple

Ce dossier accompagne le tutoriel **`tuto-navigation3-compose.html`**.
Il contient **9 petites applications Android**, une par chapitre. Faites-les **dans l'ordre** :
chacune ajoute une seule notion nouvelle.

| # | Projet | Niveau | Chapitre | Sujet |
|---|---|---|---|---|
| 1 | `01-premier-ecran` | ⭐ Débutant complet | 5 | Ma première navigation |
| 2 | `02-arguments` | ⭐ Débutant | 6 | Envoyer des informations à un écran |
| 3 | `03-operations-navigation` | ⭐⭐ Débutant + | 7 | Les opérations de navigation courantes |
| 4 | `04-etat-viewmodel` | ⭐⭐ Intermédiaire | 8 | Garder les données d'un écran (ViewModel) |
| 5 | `05-animations` | ⭐⭐ Intermédiaire | 9 | Animer le passage d'un écran à l'autre |
| 6 | `06-scenes-adaptatives` | ⭐⭐⭐ Avancé | 10 | Tablettes : deux écrans côte à côte |
| 7 | `07-onglets` | ⭐⭐⭐ Avancé | 11 | Une barre d'onglets en bas de l'écran |
| 8 | `08-tests` | ⭐⭐ Intermédiaire | 12 | Tester sa navigation |
| 9 | `09-liens-profonds` | ⭐⭐⭐ Avancé | 13 | Liens profonds et organisation du code |

## 1. Installer les outils (une seule fois)

1. Téléchargez et installez **Android Studio** depuis developer.android.com/studio.
2. Au premier lancement, laissez l'assistant installer le SDK Android.
3. Créez un émulateur : *Tools › Device Manager › + › Create Virtual Device*, choisissez un téléphone (ex. *Pixel 8*), puis une image système récente.

## 2. Ouvrir un projet

⚠️ Ouvrez **un dossier de projet** (par exemple `01-premier-ecran`), **pas** ce dossier parent.

*File › Open… › 01-premier-ecran › OK*, puis attendez la synchronisation Gradle et cliquez sur **▶ Run**.

Chaque projet a son propre `README.md` : objectifs, code à lire, choses à observer et exercices.

## 3. Comment chaque projet est organisé

```
01-premier-ecran/
├── README.md                ← commencez par lire ceci
├── app/
│   ├── build.gradle.kts     ← les bibliothèques utilisées
│   └── src/main/
│       ├── AndroidManifest.xml
│       └── java/fr/exemple/nav3/premierecran/
│           ├── App.kt         ← ★ LE code à étudier (navigation)
│           ├── MainActivity.kt← point d'entrée (identique partout)
│           └── Common.kt      ← gabarit d'écran (identique partout)
├── gradle/libs.versions.toml ← les numéros de version
└── settings.gradle.kts, build.gradle.kts, gradlew… ← configuration (à ne pas toucher)
```

Sur chaque écran, la ligne **« Pile : … »** en bas montre l'état de la navigation en direct.

## 4. Versions utilisées

| Outil | Version |
|---|---|
| Navigation 3 (`androidx.navigation3`) | 1.0.0 |
| Kotlin | 2.2.21 |
| Android Gradle Plugin | 8.12.0 |
| Gradle | 8.14.3 |
| Compose BOM | 2025.09.00 |

Elles se trouvent dans `gradle/libs.versions.toml`. Android Studio peut vous proposer de les mettre à jour :
c'est possible, mais faites-le **après** avoir réussi à lancer le projet tel quel.
