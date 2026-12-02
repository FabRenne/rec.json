# 09-liens-profonds — Liens profonds et organisation du code

**Niveau :** ⭐⭐⭐ Avancé · **Chapitre 13** du tutoriel `tuto-navigation3-compose.html`

## 🎯 Ce que vous allez apprendre

- Ouvrir l'appli directement sur un écran grâce à un **lien**
- Construire une pile complète à partir d'un lien
- Ranger le code par partie de l'appli (un dossier par fonctionnalité)

## ▶️ Lancer le projet, pas à pas

1. Ouvrez **Android Studio**, puis *File › Open…* et choisissez **ce dossier** (`09-liens-profonds`).
2. Attendez la fin de la synchronisation Gradle (barre de progression en bas). La première fois, ça peut prendre plusieurs minutes.
3. En haut, choisissez un émulateur dans la liste des appareils. Si la liste est vide, créez-en un : *Tools › Device Manager › +*.
4. Cliquez sur le bouton vert **▶ Run 'app'**.

## 📖 Visite guidée du code

Les fichiers sont dans `app/src/main/java/fr/exemple/nav3/liensprofonds/`. Lisez-les dans cet ordre :

- `App.kt` → `navigation/Navigator.kt` → `home/` → `catalog/` → `navigation/DeepLinks.kt`
- `AndroidManifest.xml` : les `intent-filter` qui déclarent les liens acceptés

> `MainActivity.kt` et `Common.kt` sont identiques dans tous les projets : vous pouvez les lire une seule fois.

## 👀 À observer

- Sur l'accueil, touchez `nav3demo://produit/p2` : la pile devient `Home › ProductList › ProductDetail(p2)`.
- Appuyez sur retour : vous passez par le catalogue, puis l'accueil.
- Depuis un terminal (l'émulateur doit tourner) :

  ```bash
  adb shell am start -a android.intent.action.VIEW -d "nav3demo://panier" fr.exemple.nav3.liensprofonds
  ```

## 🧪 À vous de jouer

- Ajoutez le lien `nav3demo://profil/modifier` qui ouvre un nouvel écran de modification du profil.
- Que se passe-t-il avec un lien inconnu, par exemple `nav3demo://n-importe-quoi` ? Lisez `backStackFromUri` pour comprendre.

## 🆘 Si ça ne marche pas

- **« Sync failed »** : vérifiez votre connexion Internet, puis *File › Sync Project with Gradle Files*.
- **Erreur sur la version de Java** : *Settings › Build, Execution, Deployment › Build Tools › Gradle › Gradle JDK* et choisissez la version 17 ou plus.
- **« SDK 36 not found »** : *Tools › SDK Manager* et installez Android 16 (API 36).
- **L'appli plante avec « Serializer for class … is not found »** : une clé n'a pas `@Serializable`.
- **L'appli plante avec « Unknown screen » / « no entry for key »** : vous avez créé une clé sans ajouter son `entry<…>` dans `entryProvider`.
