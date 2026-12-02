# 03-operations-navigation — Les opérations de navigation courantes

**Niveau :** ⭐⭐ Débutant + · **Chapitre 7** du tutoriel `tuto-navigation3-compose.html`

## 🎯 Ce que vous allez apprendre

- Ranger les opérations dans une classe **`Navigator`**
- `goTo` : ouvrir sans doublon
- `replace` : remplacer l'écran (après connexion)
- `popUpTo` : revenir plusieurs écrans en arrière d'un coup
- `resetTo` : tout effacer et recommencer (déconnexion)

## ▶️ Lancer le projet, pas à pas

1. Ouvrez **Android Studio**, puis *File › Open…* et choisissez **ce dossier** (`03-operations-navigation`).
2. Attendez la fin de la synchronisation Gradle (barre de progression en bas). La première fois, ça peut prendre plusieurs minutes.
3. En haut, choisissez un émulateur dans la liste des appareils. Si la liste est vide, créez-en un : *Tools › Device Manager › +*.
4. Cliquez sur le bouton vert **▶ Run 'app'**.

## 📖 Visite guidée du code

Les fichiers sont dans `app/src/main/java/fr/exemple/nav3/operations/`. Lisez-les dans cet ordre :

- `Navigator.kt` d'abord : chaque fonction est expliquée avec un dessin de la pile
- `App.kt` ensuite : le scénario de la boutique qui utilise ces fonctions

> `MainActivity.kt` et `Common.kt` sont identiques dans tous les projets : vous pouvez les lire une seule fois.

## 👀 À observer

- Après « Se connecter », la pile vaut `[Home]` : l'écran Connexion a disparu.
- Le bouton « Ouvrir le panier 2 fois de suite » n'ajoute `Cart` qu'une seule fois.
- « Payer » donne `[Home, Confirmation(…)]` : le retour ramène à l'accueil.

## 🧪 À vous de jouer

- Ajoutez un bouton « Modifier l'adresse » sur l'écran Paiement, qui revient à Adresse avec `popUpTo(Address)`.
- Sur l'écran Confirmation, remplacez `popUpTo(Home)` par `resetTo(Home)`. Voyez-vous une différence ? Pourquoi ?

## 🆘 Si ça ne marche pas

- **« Sync failed »** : vérifiez votre connexion Internet, puis *File › Sync Project with Gradle Files*.
- **Erreur sur la version de Java** : *Settings › Build, Execution, Deployment › Build Tools › Gradle › Gradle JDK* et choisissez la version 17 ou plus.
- **« SDK 36 not found »** : *Tools › SDK Manager* et installez Android 16 (API 36).
- **L'appli plante avec « Serializer for class … is not found »** : une clé n'a pas `@Serializable`.
- **L'appli plante avec « Unknown screen » / « no entry for key »** : vous avez créé une clé sans ajouter son `entry<…>` dans `entryProvider`.
