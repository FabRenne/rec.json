# 06-scenes-adaptatives — Tablettes : deux écrans côte à côte

**Niveau :** ⭐⭐⭐ Avancé · **Chapitre 10** du tutoriel `tuto-navigation3-compose.html`

## 🎯 Ce que vous allez apprendre

- Ce qu'est une **scène** et une **stratégie de scène**
- Afficher la liste et le détail côte à côte sur grand écran
- Ouvrir une **boîte de dialogue** comme un écran de la pile

## ▶️ Lancer le projet, pas à pas

1. Ouvrez **Android Studio**, puis *File › Open…* et choisissez **ce dossier** (`06-scenes-adaptatives`).
2. Attendez la fin de la synchronisation Gradle (barre de progression en bas). La première fois, ça peut prendre plusieurs minutes.
3. En haut, choisissez un émulateur dans la liste des appareils. Si la liste est vide, créez-en un : *Tools › Device Manager › +*.
4. Cliquez sur le bouton vert **▶ Run 'app'**.

## 📖 Visite guidée du code

Les fichiers sont dans `app/src/main/java/fr/exemple/nav3/scenes/`. Lisez-les dans cet ordre :

- `App.kt` : le commentaire du haut, puis les deux stratégies dans `App()`

> `MainActivity.kt` et `Common.kt` sont identiques dans tous les projets : vous pouvez les lire une seule fois.

## 👀 À observer

- Sur un téléphone en portrait : un seul écran à la fois.
- Sur un émulateur **Tablet** ou **Foldable** (ou en paysage) : la liste à gauche, le message à droite.
- « Supprimer… » ouvre une boîte de dialogue ; le bouton retour la ferme.

## 🧪 À vous de jouer

- Changez le texte affiché à droite quand aucun message n'est sélectionné.
- Ajoutez un bouton « Répondre » qui ouvre un écran `Reply(id)` marqué `ListDetailSceneStrategy.extraPane()`.

## 🆘 Si ça ne marche pas

- **« Sync failed »** : vérifiez votre connexion Internet, puis *File › Sync Project with Gradle Files*.
- **Erreur sur la version de Java** : *Settings › Build, Execution, Deployment › Build Tools › Gradle › Gradle JDK* et choisissez la version 17 ou plus.
- **« SDK 36 not found »** : *Tools › SDK Manager* et installez Android 16 (API 36).
- **L'appli plante avec « Serializer for class … is not found »** : une clé n'a pas `@Serializable`.
- **L'appli plante avec « Unknown screen » / « no entry for key »** : vous avez créé une clé sans ajouter son `entry<…>` dans `entryProvider`.
