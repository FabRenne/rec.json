# 04-etat-viewmodel — Garder les données d'un écran (ViewModel)

**Niveau :** ⭐⭐ Intermédiaire · **Chapitre 8** du tutoriel `tuto-navigation3-compose.html`

## 🎯 Ce que vous allez apprendre

- Pourquoi un texte saisi peut « disparaître », et comment l'éviter avec `rememberSaveable`
- Ce qu'est un **décorateur** d'entrée
- Ce qu'est un **ViewModel**, et comment chaque écran de la pile obtient le sien
- Quand un ViewModel est détruit (`onCleared`)

## ▶️ Lancer le projet, pas à pas

1. Ouvrez **Android Studio**, puis *File › Open…* et choisissez **ce dossier** (`04-etat-viewmodel`).
2. Attendez la fin de la synchronisation Gradle (barre de progression en bas). La première fois, ça peut prendre plusieurs minutes.
3. En haut, choisissez un émulateur dans la liste des appareils. Si la liste est vide, créez-en un : *Tools › Device Manager › +*.
4. Cliquez sur le bouton vert **▶ Run 'app'**.

## 📖 Visite guidée du code

Les fichiers sont dans `app/src/main/java/fr/exemple/nav3/etat/`. Lisez-les dans cet ordre :

- `App.kt` : le grand commentaire du haut, puis `App()` (les décorateurs), puis `NoteDetailViewModel`

> `MainActivity.kt` et `Common.kt` sont identiques dans tous les projets : vous pouvez les lire une seule fois.

## 👀 À observer

- Tapez « projet » dans le filtre, ouvrez une note, revenez : le texte est toujours là.
- Les compteurs **créés / détruits** en haut de la liste évoluent quand vous ouvrez et fermez des notes.
- Dans Android Studio, onglet **Logcat**, tapez `Nav3` dans le filtre pour voir les messages.

## 🧪 À vous de jouer

- Remplacez `rememberSaveable` par `remember` dans `NoteListScreen`, et observez ce qui change.
- Retirez `rememberViewModelStoreNavEntryDecorator()` : les notes partagent alors le même ViewModel ! Observez le numéro affiché.

## 🆘 Si ça ne marche pas

- **« Sync failed »** : vérifiez votre connexion Internet, puis *File › Sync Project with Gradle Files*.
- **Erreur sur la version de Java** : *Settings › Build, Execution, Deployment › Build Tools › Gradle › Gradle JDK* et choisissez la version 17 ou plus.
- **« SDK 36 not found »** : *Tools › SDK Manager* et installez Android 16 (API 36).
- **L'appli plante avec « Serializer for class … is not found »** : une clé n'a pas `@Serializable`.
- **L'appli plante avec « Unknown screen » / « no entry for key »** : vous avez créé une clé sans ajouter son `entry<…>` dans `entryProvider`.
