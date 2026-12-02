# 01-premier-ecran — Ma première navigation

**Niveau :** ⭐ Débutant complet · **Chapitre 5** du tutoriel `tuto-navigation3-compose.html`

## 🎯 Ce que vous allez apprendre

- Ce qu'est une **clé** d'écran (`NavKey`) et pourquoi on écrit `@Serializable`
- Créer la **pile** de navigation avec `rememberNavBackStack(Home)`
- Afficher le bon écran avec **`NavDisplay`**
- Ouvrir un écran avec `backStack.add(…)` et revenir avec `backStack.removeLastOrNull()`

## ▶️ Lancer le projet, pas à pas

1. Ouvrez **Android Studio**, puis *File › Open…* et choisissez **ce dossier** (`01-premier-ecran`).
2. Attendez la fin de la synchronisation Gradle (barre de progression en bas). La première fois, ça peut prendre plusieurs minutes.
3. En haut, choisissez un émulateur dans la liste des appareils. Si la liste est vide, créez-en un : *Tools › Device Manager › +*.
4. Cliquez sur le bouton vert **▶ Run 'app'**.

## 📖 Visite guidée du code

Les fichiers sont dans `app/src/main/java/fr/exemple/nav3/premierecran/`. Lisez-les dans cet ordre :

- `App.kt` : tout est là, lisez les commentaires ①, ② et ③ dans l'ordre
- `Common.kt` : le gabarit d'écran (pas de navigation dedans, vous pouvez le survoler)

> `MainActivity.kt` et `Common.kt` sont identiques dans tous les projets : vous pouvez les lire une seule fois.

## 👀 À observer

- La ligne **« Pile : … »** en bas de l'écran change à chaque clic.
- Tournez l'émulateur (bouton ⟳ dans sa barre d'outils) : la pile est conservée.
- Revenez en arrière jusqu'à l'accueil, puis encore une fois : l'appli se ferme.

## 🧪 À vous de jouer

- Ajoutez un écran **Contact** : créez la clé `Contact`, son `entry<Contact> { … }`, et un bouton pour l'ouvrir depuis l'accueil.
- Supprimez `@Serializable` devant `Settings`, ouvrez les paramètres puis tournez l'écran : l'appli plante. Lisez l'erreur dans Logcat, puis remettez `@Serializable` !
- Dans l'écran À propos, ajoutez un bouton qui ouvre… À propos. Que devient la pile ?

## 🆘 Si ça ne marche pas

- **« Sync failed »** : vérifiez votre connexion Internet, puis *File › Sync Project with Gradle Files*.
- **Erreur sur la version de Java** : *Settings › Build, Execution, Deployment › Build Tools › Gradle › Gradle JDK* et choisissez la version 17 ou plus.
- **« SDK 36 not found »** : *Tools › SDK Manager* et installez Android 16 (API 36).
- **L'appli plante avec « Serializer for class … is not found »** : une clé n'a pas `@Serializable`.
- **L'appli plante avec « Unknown screen » / « no entry for key »** : vous avez créé une clé sans ajouter son `entry<…>` dans `entryProvider`.
