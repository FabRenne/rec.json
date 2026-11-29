# 02-arguments — Passer des arguments

Projet d'exemple de la **section 5** du tutoriel *Navigation 3 pour Compose*.

## Ce que montre ce projet

- Porter les arguments dans une `data class` clé (`ProductDetail(productId, fromPromo)`)
- Recevoir la clé typée dans `entry<ProductDetail> { key -> … }`
- Empiler plusieurs clés du même type avec des arguments différents
- Écrire le même `entryProvider` avec un simple `when` (constante `UTILISER_DSL`)

## Lancer

1. Ouvrez ce dossier dans Android Studio (*File › Open*).
2. Laissez Gradle se synchroniser.
3. Lancez la configuration `app` sur un émulateur ou un appareil (Android 6.0 / API 23 minimum).

En ligne de commande : `./gradlew installDebug`

## À observer

Ouvrez un produit en promotion puis un produit similaire : deux `ProductDetail` différents s'empilent.

## Fichiers principaux

Package `fr.exemple.nav3.arguments` dans `app/src/main/java/` :

- `MainActivity.kt`
- `Common.kt (écran commun + affichage de la pile)`
- `App.kt`
