# 02-arguments — Envoyer des informations à un écran

**Niveau :** ⭐ Débutant · **Chapitre 6** du tutoriel `tuto-navigation3-compose.html`

## 🎯 Ce que vous allez apprendre

- Mettre des informations **dans une clé** avec une `data class`
- Récupérer la clé dans `entry<ProductDetail> { key -> … }`
- Avoir plusieurs fois le même type d'écran dans la pile, avec des informations différentes

## ▶️ Lancer le projet, pas à pas

1. Ouvrez **Android Studio**, puis *File › Open…* et choisissez **ce dossier** (`02-arguments`).
2. Attendez la fin de la synchronisation Gradle (barre de progression en bas). La première fois, ça peut prendre plusieurs minutes.
3. En haut, choisissez un émulateur dans la liste des appareils. Si la liste est vide, créez-en un : *Tools › Device Manager › +*.
4. Cliquez sur le bouton vert **▶ Run 'app'**.

## 📖 Visite guidée du code

Les fichiers sont dans `app/src/main/java/fr/exemple/nav3/arguments/`. Lisez-les dans cet ordre :

- `App.kt` : les deux clés en haut, puis `App()`, puis les écrans

> `MainActivity.kt` et `Common.kt` sont identiques dans tous les projets : vous pouvez les lire une seule fois.

## 👀 À observer

- Ouvrez le **Casque audio** (en promo) : la bannière 🎉 s'affiche car `fromPromo = true`.
- Dans la fiche, touchez un produit similaire : deux `ProductDetail` différents sont dans la pile.
- Le retour ramène au produit précédent, puis au catalogue.

## 🧪 À vous de jouer

- Ajoutez un paramètre `quantity: Int = 1` à `ProductDetail` et affichez-le dans la fiche.
- Ajoutez un sixième produit dans `Catalog`.
- Remplacez `entryProvider { … }` par la version avec `when` donnée en commentaire.

## 🆘 Si ça ne marche pas

- **« Sync failed »** : vérifiez votre connexion Internet, puis *File › Sync Project with Gradle Files*.
- **Erreur sur la version de Java** : *Settings › Build, Execution, Deployment › Build Tools › Gradle › Gradle JDK* et choisissez la version 17 ou plus.
- **« SDK 36 not found »** : *Tools › SDK Manager* et installez Android 16 (API 36).
- **L'appli plante avec « Serializer for class … is not found »** : une clé n'a pas `@Serializable`.
- **L'appli plante avec « Unknown screen » / « no entry for key »** : vous avez créé une clé sans ajouter son `entry<…>` dans `entryProvider`.
