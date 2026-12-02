# 08-tests — Tester sa navigation

**Niveau :** ⭐⭐ Intermédiaire · **Chapitre 12** du tutoriel `tuto-navigation3-compose.html`

## 🎯 Ce que vous allez apprendre

- Ce qu'est un **test automatique**
- Tester le `Navigator` sans émulateur (tests unitaires)
- Tester l'appli en cliquant automatiquement sur les boutons (tests d'interface)

## ▶️ Lancer le projet, pas à pas

1. Ouvrez **Android Studio**, puis *File › Open…* et choisissez **ce dossier** (`08-tests`).
2. Attendez la fin de la synchronisation Gradle (barre de progression en bas). La première fois, ça peut prendre plusieurs minutes.
3. En haut, choisissez un émulateur dans la liste des appareils. Si la liste est vide, créez-en un : *Tools › Device Manager › +*.
4. Cliquez sur le bouton vert **▶ Run 'app'**.

## 📖 Visite guidée du code

Les fichiers sont dans `app/src/main/java/fr/exemple/nav3/tests/`. Lisez-les dans cet ordre :

- `app/src/test/…/NavigatorTest.kt` : les tests unitaires
- `app/src/androidTest/…/AppUiTest.kt` : les tests d'interface

> `MainActivity.kt` et `Common.kt` sont identiques dans tous les projets : vous pouvez les lire une seule fois.

## 👀 À observer

- Clic droit sur `NavigatorTest.kt` › **Run** : 8 tests verts en une seconde.
- Démarrez un émulateur, puis clic droit sur `AppUiTest.kt` › **Run** : l'appli se pilote toute seule.

## 🧪 À vous de jouer

- Cassez volontairement `goTo` dans `Navigator.kt` (supprimez le `if`) et relancez les tests : lesquels échouent ?
- Écrivez un test pour `replace` quand la pile est vide.

## 🆘 Si ça ne marche pas

- **« Sync failed »** : vérifiez votre connexion Internet, puis *File › Sync Project with Gradle Files*.
- **Erreur sur la version de Java** : *Settings › Build, Execution, Deployment › Build Tools › Gradle › Gradle JDK* et choisissez la version 17 ou plus.
- **« SDK 36 not found »** : *Tools › SDK Manager* et installez Android 16 (API 36).
- **L'appli plante avec « Serializer for class … is not found »** : une clé n'a pas `@Serializable`.
- **L'appli plante avec « Unknown screen » / « no entry for key »** : vous avez créé une clé sans ajouter son `entry<…>` dans `entryProvider`.
