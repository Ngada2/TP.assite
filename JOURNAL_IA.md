# Journal IA — Groupe 7

| Date | Issue / PR | Outil | Demande faite à l'IA | Gardé dans la PR | Rejeté / corrigé (pourquoi) |
|---|---|---|---|---|---|
| 03/12/2026 | #1 / #2 | ChatGPT | Créer les méthodes d'ajout, de recherche, de modification et de suppression. | Une classe générique `StockageCrud` et 17 vérifications. | Les doublons, identifiants vides et objets nuls sont refusés pour éviter les erreurs de stockage. |

## Bilan technique

Le CRUD utilise une `LinkedHashMap` pour retrouver les objets par identifiant et conserver leur ordre d'insertion. La méthode `lister()` renvoie une copie de la liste afin d'éviter une suppression accidentelle dans le stockage.

La compilation sous Java 21 et les 17 vérifications ont réussi. Les tests couvrent notamment les doublons, les identifiants inexistants et les valeurs nulles.

Les données sont encore stockées en mémoire. L'intégration aux classes métier et les tests JUnit restent à faire. La PR #2 est ouverte et sa revue humaine n'a pas encore eu lieu.
