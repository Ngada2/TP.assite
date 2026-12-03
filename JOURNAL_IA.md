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
| 03/12/2026 | PR #15 | ChatGPT | Implémentation de référence du modèle UML, services, menu et tests | Classes du diagramme, héritage, associations, `obtenirInfos()`, `obtenirRole()`, `reserverVol()`, affectation des équipages, `planifierVol()`, `verifierDisponibilite()`, menu et tests | Contrôle des créneaux, capacité des avions et cohérence des réservations ; inclut les fonctionnalités [Humain] de la section 6. |
| 03/12/2026 | exemple/modele-complet | ChatGPT | Compléter les opérations CRUD et la gestion du remplacement d'équipage | Modifications des métadonnées, suppressions contrôlées et trois tests | Contrôle de capacité et préservation des relations. |
| 03/12/2026 | exemple/modele-complet | ChatGPT | Bonus statistiques et rapports | Bilan de vol, classement des destinations, recettes et quatre tests JUnit | Données déclarées manuellement, exclusion des vols annulés et refus des doublons. |

## Bilan technique

Le CRUD utilise une `LinkedHashMap` pour retrouver les objets par identifiant et conserver leur ordre d'insertion. La méthode `lister()` renvoie une copie de la liste afin d'éviter une suppression accidentelle dans le stockage.

La compilation sous Java 21 et les 17 vérifications ont réussi. Les tests couvrent notamment les doublons, les identifiants inexistants et les valeurs nulles.

Les données sont stockées en mémoire. La compilation Maven et les 27 tests JUnit sont validés sur main (run 47175896465) et sur v0.1 (run 47177255346). Les PR #15 et #16 ont été approuvées par enzogaudiot et fusionnées par Ngada2 le 03/12/2026. Approbations enregistrées sans commentaire de revue. Les PR #2, #3, #12, #13 et #14 restent ouvertes. La release v0.1 est publiée.
