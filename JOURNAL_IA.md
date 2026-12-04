# JOURNAL_IA — Gestion de compagnie aérienne

**Groupe 7 — ISEP**

**Mohamed Ngada NDOYE et Enzo GAUDIOT**

## Accompagnement technique

Outil utilisé : ChatGPT pour les interventions recensées ci-dessous.

| Date | Issue / PR | Intervention | Éléments retenus et adaptations (justifications) |
|---|---|---|---|
| 03/12/2026 | Issues #1 à #11 | Organisation du projet | Structuration du dépôt, des issues et des branches. |
| 03/12/2026 | PR #3 | Configuration du projet | Socle Maven, Java 21, README et point d'entrée ; compilation vérifiée sur la branche d'intégration. |
| 03/12/2026 | #1 / PR #2 | Génération des méthodes CRUD | Registre générique `StockageCrud` et 17 vérifications ; refus des doublons, identifiants vides et objets nuls pour préserver la cohérence du stockage. |
| 03/12/2026 | #7 / PR #12 | Consultation et annulation des réservations | Service générique et 6 vérifications ; conservation de l'historique des réservations annulées et raccordement du statut métier. |
| 03/12/2026 | #9 / PR #13 | Consultation et annulation des vols | Service générique et 6 vérifications ; conservation de l'historique et prise en compte des réservations associées lors de l'intégration. |
| 03/12/2026 | #10 / PR #14 | Affectation des avions | Service de sélection et 5 vérifications ; conservation de l'état du vol si aucun appareil ne convient, contrôle des créneaux dans le modèle métier. |
| 03/12/2026 | PR #16 / integration/apercu | Génération des tests et intégration des services | Configuration JUnit et Maven ; 34 vérifications autonomes puis 8 cas limites supplémentaires ; exécutions CI 47158346020 et 47163373038. |
| 03/12/2026 | PR #15 / exemple/modele-complet | Génération du modèle objet de référence, des méthodes métier, du menu et des tests | Classes du diagramme, héritage, associations, `obtenirInfos()`, `obtenirRole()`, `reserverVol()`, affectation des équipages, `planifierVol()`, `verifierDisponibilite()` (fonctionnalités [Humain] de la section 6 incluses). Contrôle des créneaux, des capacités et de la cohérence des réservations. |
| 03/12/2026 | PR #15 | Complément des opérations CRUD et de la gestion des équipages | Modification des métadonnées, suppressions contrôlées et trois tests ; préservation des relations et contrôle de capacité. |
| 03/12/2026 | PR #15 | Génération des fonctionnalités avancées | Bilans de vol, classement des destinations, recettes et quatre tests JUnit ; données déclarées manuellement, exclusion des vols annulés et refus des doublons. |
| 03/12/2026 | PR #17 | Assistance à la rédaction | Actualisation des statuts des PR, de la CI et de la publication de v0.1. |
| 04/12/2026 | docs/journal-structure | Assistance à la rédaction | Réorganisation du journal selon le format de compte rendu ; conservation du détail des contributions, des adaptations et des résultats. |
| 04/12/2026 | #21 / feat/api-vols-simulee | Génération du client API HTTP/JSON et du jeu d'offres simulées | OkHttp, Jackson, interface substituable et recherche par codes d'aéroport ; absence de clé en dur ; consultation séparée du planning, car les offres ne fournissent pas d'arrivée. Mockito ajouté au pom pour les tests à venir. |
| 04/12/2026 | #20 / PR #26 | Génération des fonctions CSV et intégration au menu | Lecture UTF-8, contrôle des lignes et des doublons, export en ajout avec échappement des champs ; format complété par les horaires d'arrivée. |
| 04/12/2026 | #21 / PR #26 | Import des offres API dans le registre | Client injecté via une interface ; durée estimée saisie par l'utilisateur, aéroports existants et contrôle des doublons. |
| 04/12/2026 | PR #25 | Correction de la configuration Maven | BOM JUnit 5.11.4 pour aligner les dépendances transitives de Mockito ; CI de la PR réussie. |
| 04/12/2026 | PR #26 | Génération de tests complémentaires de validation après implémentation | 8 tests CSV/API et un test d'annulation ; fichiers temporaires, Mockito sans réseau, contrôles des doublons, accents, erreurs et annulations répétées. Ces tests ne constituent pas les tests contrat préalables du binôme. |

| 04/12/2026 | #23 / audit/annulation-siege | Audit des tests par injection de défaut | Suppression temporaire de la libération des places : trois échecs sur 36 tests ; restauration du code sur la branche d'audit sans modification de main. |
| 04/12/2026 | #24 / docs/preparation-v1 | Mise à jour documentaire | Actualisation des résultats, des limites, des instructions et des notes de version proposées. |

## Démarche de travail

L'application repose sur une architecture orientée objet pour gérer les personnes, les avions, les vols et les réservations. Les principaux choix techniques portent sur la centralisation des registres, l'héritage, les associations et la gestion des disponibilités horaires.

Le registre générique utilise une `LinkedHashMap` pour retrouver les objets par identifiant et préserver leur ordre d'insertion. La méthode `lister()` renvoie une copie de la liste pour éviter les suppressions accidentelles dans le registre.

Le modèle de référence, les services, les méthodes métier, le menu et les tests associés ont été générés avec ChatGPT. Les PR #15 et #16 ont été approuvées par Enzo GAUDIOT et fusionnées par Mohamed Ngada NDOYE le 3 décembre 2026.

## Corrections apportées

- Harmonisation des registres et contrôle des identifiants uniques.
- Refus des doublons, des identifiants vides et des objets nuls.
- Vérification des chevauchements horaires et de la capacité des avions.
- Gestion des réservations multiples et libération des places après annulation.
- Conservation de l'historique des annulations et préservation des associations entre classes.
- Vérification des statistiques et exclusion des vols annulés.

## Résultats

La première version comportait 27 tests JUnit validés :

- 12 tests de services.
- 11 tests métier.
- 4 tests de statistiques.
- [Intégration continue sur main](https://github.com/Ngada2/TP.assite/actions/runs/47175896465) validée.
- [Intégration continue sur v0.1](https://github.com/Ngada2/TP.assite/actions/runs/47177255346) validée.
- [CI après la PR #17](https://github.com/Ngada2/TP.assite/actions/runs/47185403757) validée.
- [Release v0.1](https://github.com/Ngada2/TP.assite/releases/tag/v0.1) publiée.

La seconde séance porte le total à **36 tests** : 8 tests CSV/API et un test complémentaire d'annulation. [CI sur main après PR #26](https://github.com/Ngada2/TP.assite/actions/runs/47321949747) : 36 tests, aucun échec, aucune erreur, aucun test ignoré. [Audit par injection de défaut](https://github.com/Ngada2/TP.assite/actions/runs/47321419675) : trois échecs attendus. Les PR #25 et #26 ont été approuvées par Enzo GAUDIOT et fusionnées.

## Points restant à approfondir

Les revues argumentées restent à compléter : les approbations des PR #15, #16, #25 et #26 ont été enregistrées sans commentaire de revue. Les PR #2, #3, #12, #13 et #14 restent ouvertes au moment de cette mise à jour.

Les registres sont stockés en mémoire et l'export CSV des réservations est disponible. Les bilans de vol sont renseignés manuellement. Les tests contrat indépendants du binôme restent à intégrer.

## Bilan

Le projet couvre la gestion des personnes, des avions, des équipages, des vols, des réservations et des statistiques, ainsi que l'import CSV, l'export des réservations et l'intégration d'offres HTTP/JSON.

ChatGPT a été utilisé pour l'organisation du projet, la génération du modèle et des méthodes, l'intégration des services, la création des tests et la documentation. Les résultats techniques ont été vérifiés avec Maven, JUnit et GitHub Actions.
