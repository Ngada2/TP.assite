# Contribution IA — Stockage CRUD

Issue #1, pull request #2. Code produit par ChatGPT ; revue humaine en attente.

## Utilisation

`StockageCrud<T>` stocke les objets en mémoire à partir d'un identifiant `String`.

| Méthode | Résultat |
|---|---|
| `ajouter(id, objet)` | `true` si ajouté, `false` si doublon ou argument invalide |
| `chercher(id)` | Objet associé, ou `null` |
| `modifier(id, objet)` | `true` si remplacé, `false` si absent ou objet nul |
| `supprimer(id)` | `true` si supprimé, `false` si absent |
| `lister()` | Copie de la liste des objets dans leur ordre d'insertion |

## Tests

Depuis la racine du dépôt :

```sh
javac -Xlint:all -d target/classes src/main/java/fr/isep/compagnie/StockageCrud.java src/test/java/fr/isep/compagnie/StockageCrudTest.java
java -cp target/classes fr.isep.compagnie.StockageCrudTest
```

Vérification du 3 décembre 2026 : les deux fichiers récupérés depuis GitHub ont été reproduits localement, leurs identifiants de blobs Git correspondent aux fichiers du dépôt, et les 17 assertions ont réussi sous Java 21. Les tests sont autonomes, pas encore sous JUnit.

## Limites à examiner lors de la revue

- Le stockage est en mémoire, sans sauvegarde persistante.
- Les identifiants sont sensibles à la casse et les espaces ne sont pas normalisés.
- La liste retournée est indépendante du stockage, mais les objets eux-mêmes restent des références.
- Le modèle métier n'est pas encore implémenté et l'intégration à Maven reste à réaliser.

## Informations pour le journal IA

| Date | Issue / PR | Outil | Demande | Gardé | Rejeté / corrigé (pourquoi) |
|---|---|---|---|---|---|
| 03/12/2026 | #1 / #2 | ChatGPT | CRUD générique et vérifications | À décider par le binôme après revue | À compléter par le binôme |

Ce tableau documente la contribution et ne constitue pas une validation humaine.
