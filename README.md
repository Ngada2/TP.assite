# Gestion de compagnie aérienne — Groupe 7

Exemple intégré pour étudier le fonctionnement du projet Java. Cette branche est un exemple produit avec assistance IA, distinct du rendu évalué : le modèle et certaines méthodes sont réservés au travail humain par le sujet.

## Installation

JDK 21 et Maven. Dans IntelliJ IDEA, ouvrir le dossier contenant le fichier pom.xml.

```sh
mvn clean verify
java -cp target/classes org.example.Main
```

Le programme démarre avec un menu en console et des données vides.

## Exemple d'utilisation

1. Créer deux aéroports, par exemple CDG et LYS (option 1).
2. Ajouter un avion F-A1, modèle A320, capacité 180 (option 2).
3. Ajouter un passager P1, un pilote E1 et un membre cabine E2 (options 3 à 5).
4. Planifier V1 de CDG à LYS avec des dates au format 2027-01-01T10:00 (option 6).
5. Affecter un avion et l'équipage E1/E2 (options 7 et 8).
6. Réserver V1 pour P1 avec le numéro R1 (option 9).
7. Consulter, modifier ou annuler la réservation ; lister les vols et le planning.

## Architecture

- Personne, Passager, Employe, Pilote, PersonnelCabine : héritage et rôles.
- Aeroport, Avion, Vol, Reservation : modèle de gestion.
- Compagnie : coordination des opérations et vérifications.
- StockageCrud et services : stockage et fonctions de recherche/annulation/affectation.
- Main : menu console.

## Choix techniques

Les identifiants sont uniques dans chaque registre. Les créneaux contigus sont autorisés et les chevauchements refusés. Une réservation peut contenir plusieurs vols ; si un vol est annulé, les réservations qui le contiennent sont intégralement annulées et leurs places libérées. Les suppressions physiques des vols et réservations sont limitées aux éléments annulés ; les objets référencés ne peuvent pas être supprimés. Les contrôles d'équipage passent par Compagnie. Les données ne sont pas persistantes. Le menu permet également de modifier les coordonnées, les métadonnées des aéroports et les modèles/capacités des appareils, de consulter un vol ou un rôle et de supprimer un élément sans casser ses relations. Les identifiants et attributs spécifiques aux sous-types restent fixes. Le bonus statistiques et revenus n'est pas implémenté.

## Tests

La [CI de la branche d'intégration](https://github.com/Ngada2/TP.assite/actions/runs/47163373038) a validé les 12 tests JUnit des services. Onze tests métier supplémentaires sont ajoutés sur cette branche ; vérifier la CI de ce nouveau commit.

## Contributions

Voir [JOURNAL_IA.md](JOURNAL_IA.md). Cet exemple ne remplace ni les contributions humaines exigées, ni la revue du binôme.
