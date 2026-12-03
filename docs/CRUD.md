# Stockage CRUD

Issue #1 — PR #2.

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

Vérification du 3 décembre 2026 : les deux fichiers récupérés depuis GitHub ont été reproduits localement, leurs identifiants de blobs Git correspondent aux fichiers du dépôt, et les 17 assertions ont réussi sous Java 21. Ces vérifications initiales sont autonomes ; elles sont également exécutées dans la suite JUnit de la version intégrée.

## Caractéristiques techniques

- Le stockage est en mémoire, sans sauvegarde persistante.
- Les identifiants sont sensibles à la casse et les espaces ne sont pas normalisés.
- La liste retournée est indépendante du stockage, mais les objets eux-mêmes restent des références.
- Le stockage est intégré au modèle métier et à la compilation Maven sur cette branche.

## Suivi

Voir le [journal des contributions](../JOURNAL_IA.md).
