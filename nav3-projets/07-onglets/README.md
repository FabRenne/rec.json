# 07-onglets — Une barre d'onglets en bas de l'écran

**Niveau :** ⭐⭐⭐ Avancé · **Chapitre 11** du tutoriel `tuto-navigation3-compose.html`

## 🎯 Ce que vous allez apprendre

- Utiliser **une pile par onglet**
- Choisir quelle pile montrer à `NavDisplay`
- Gérer le bouton retour avec plusieurs onglets

## ▶️ Lancer le projet, pas à pas

1. Ouvrez **Android Studio**, puis *File › Open…* et choisissez **ce dossier** (`07-onglets`).
2. Attendez la fin de la synchronisation Gradle (barre de progression en bas). La première fois, ça peut prendre plusieurs minutes.
3. En haut, choisissez un émulateur dans la liste des appareils. Si la liste est vide, créez-en un : *Tools › Device Manager › +*.
4. Cliquez sur le bouton vert **▶ Run 'app'**.

## 📖 Visite guidée du code

Les fichiers sont dans `app/src/main/java/fr/exemple/nav3/onglets/`. Lisez-les dans cet ordre :

- `App.kt` : le commentaire du haut, puis `App()`, puis `appEntries`

> `MainActivity.kt` et `Common.kt` sont identiques dans tous les projets : vous pouvez les lire une seule fois.

## 👀 À observer

- Ouvrez un article dans Accueil, allez dans Profil, revenez dans Accueil : l'article est toujours là.
- Depuis l'onglet Recherche (premier écran), le retour ramène à l'onglet Accueil.
- Touchez l'onglet déjà sélectionné : vous revenez à son premier écran.

## 🧪 À vous de jouer

- Ajoutez un quatrième onglet **Favoris**.
- Faites en sorte que le retour depuis n'importe quel onglet ferme l'appli directement.

## 🆘 Si ça ne marche pas

- **« Sync failed »** : vérifiez votre connexion Internet, puis *File › Sync Project with Gradle Files*.
- **Erreur sur la version de Java** : *Settings › Build, Execution, Deployment › Build Tools › Gradle › Gradle JDK* et choisissez la version 17 ou plus.
- **« SDK 36 not found »** : *Tools › SDK Manager* et installez Android 16 (API 36).
- **L'appli plante avec « Serializer for class … is not found »** : une clé n'a pas `@Serializable`.
- **L'appli plante avec « Unknown screen » / « no entry for key »** : vous avez créé une clé sans ajouter son `entry<…>` dans `entryProvider`.
