# 05-animations — Animer le passage d'un écran à l'autre

**Niveau :** ⭐⭐ Intermédiaire · **Chapitre 9** du tutoriel `tuto-navigation3-compose.html`

## 🎯 Ce que vous allez apprendre

- Une animation pour **toute l'appli** : `transitionSpec` et `popTransitionSpec`
- Une animation pour **un seul écran**, avec `metadata`
- Les animations de base : glissement, fondu, zoom

## ▶️ Lancer le projet, pas à pas

1. Ouvrez **Android Studio**, puis *File › Open…* et choisissez **ce dossier** (`05-animations`).
2. Attendez la fin de la synchronisation Gradle (barre de progression en bas). La première fois, ça peut prendre plusieurs minutes.
3. En haut, choisissez un émulateur dans la liste des appareils. Si la liste est vide, créez-en un : *Tools › Device Manager › +*.
4. Cliquez sur le bouton vert **▶ Run 'app'**.

## 📖 Visite guidée du code

Les fichiers sont dans `app/src/main/java/fr/exemple/nav3/animations/`. Lisez-les dans cet ordre :

- `App.kt` : le commentaire du haut explique le vocabulaire des animations

> `MainActivity.kt` et `Common.kt` sont identiques dans tous les projets : vous pouvez les lire une seule fois.

## 👀 À observer

- Comparez les quatre boutons.
- Sur Android 14 ou plus, faites le geste retour **lentement** : vous voyez l'écran précédent apparaître.

## 🧪 À vous de jouer

- Passez `DUREE` à `2000` pour observer les animations au ralenti.
- Donnez à l'écran Glissement une animation verticale (`slideInVertically`).

## 🆘 Si ça ne marche pas

- **« Sync failed »** : vérifiez votre connexion Internet, puis *File › Sync Project with Gradle Files*.
- **Erreur sur la version de Java** : *Settings › Build, Execution, Deployment › Build Tools › Gradle › Gradle JDK* et choisissez la version 17 ou plus.
- **« SDK 36 not found »** : *Tools › SDK Manager* et installez Android 16 (API 36).
- **L'appli plante avec « Serializer for class … is not found »** : une clé n'a pas `@Serializable`.
- **L'appli plante avec « Unknown screen » / « no entry for key »** : vous avez créé une clé sans ajouter son `entry<…>` dans `entryProvider`.
