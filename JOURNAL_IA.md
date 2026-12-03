# Journal IA — Groupe 7

| Date | Issue / PR | Outil | Demande faite à l'IA | Gardé dans la PR | Rejeté / corrigé (pourquoi) |
|---|---|---|---|---|---|
| 03/12/2026 | #1 / #2 | ChatGPT | Créer les méthodes d'ajout, de recherche, de modification et de suppression. | Une classe générique `StockageCrud` et 17 vérifications. | Les doublons, identifiants vides et objets nuls sont refusés pour éviter les erreurs de stockage. |
| 03/12/2026 | #7 / #12 | ChatGPT | Consultation et annulation des réservations | Service générique et 6 vérifications | Conservation des réservations annulées ; statut métier à raccorder. |
| 03/12/2026 | #9 / #13 | ChatGPT | Consultation et annulation des vols | Service générique et 6 vérifications | Conservation des vols annulés ; conséquences sur les réservations à intégrer. |
| 03/12/2026 | #10 / #14 | ChatGPT | Affectation d'un avion disponible | Service de sélection et 5 vérifications | Pas de changement si aucun avion disponible ; contrôle horaire à raccorder. |
| 03/12/2026 | PR #3 | ChatGPT | Socle Maven et point d'entrée | Projet Java 21 et README | Compilation Maven vérifiée sur la branche d'intégration. |
| 03/12/2026 | integration/apercu | ChatGPT | Préparer une branche d'essai intégrée | JUnit et configuration Maven | 34 vérifications autonomes ; Maven et JUnit réussis sur GitHub Actions (run 47158346020). |
| 03/12/2026 | integration/apercu | ChatGPT | Élargir la couverture JUnit | 8 nouveaux cas limites en plus des 4 séries initiales | GitHub Actions vert : run 47163373038. |
| 03/12/2026 | exemple/modele-complet | ChatGPT | Exemple de modèle UML, services, menu et tests d'intégration | Modèle de référence, menu et tests | Implémentation de référence générée par IA, y compris les méthodes des zones Humain. |
| 03/12/2026 | exemple/modele-complet | ChatGPT | Compléter les opérations CRUD et la gestion du remplacement d'équipage | Modifications des métadonnées, suppressions contrôlées et trois tests | Contrôle de capacité et préservation des relations. |
| 03/12/2026 | exemple/modele-complet | ChatGPT | Bonus statistiques et rapports | Bilan de vol, classement des destinations, recettes et quatre tests JUnit | Données déclarées manuellement, exclusion des vols annulés et refus des doublons. |

## Bilan technique

Le CRUD utilise une `LinkedHashMap` pour retrouver les objets par identifiant et conserver leur ordre d'insertion. La méthode `lister()` renvoie une copie de la liste afin d'éviter une suppression accidentelle dans le stockage.

La compilation sous Java 21 et les 17 vérifications ont réussi. Les tests couvrent notamment les doublons, les identifiants inexistants et les valeurs nulles.

Les données sont stockées en mémoire. Les PR #2, #12, #13 et #14 restent ouvertes. Les deux exécutions précédentes de Maven ont réussi. Le modèle intégré compte onze tests métier supplémentaires. La compilation et les 23 tests JUnit ont été validés par GitHub Actions (run 47165182034). La branche de référence n'est pas fusionnée ; aucune revue humaine ni release n'est enregistrée.
