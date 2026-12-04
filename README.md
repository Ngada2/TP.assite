# Gestion de compagnie aérienne — Groupe 7

Application Java de gestion des personnes, des avions, des vols et des réservations d'une compagnie aérienne.

## Installation

JDK 21 et Maven. Dans IntelliJ IDEA, ouvrir le dossier contenant le fichier pom.xml.

```sh
mvn clean verify
mvn dependency:copy-dependencies
java -cp "target/classes:target/dependency/*" org.example.Main
```

Sous Windows, remplacer `:` par `;` dans le classpath. Dans IntelliJ, recharger le projet Maven puis exécuter `Main`.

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
- FichiersCsv : import des vols et export des réservations.
- FlightApiClient, HttpFlightApiClient, OffreVol : consultation et intégration des offres.
- Main : menu console.

## Choix techniques

Les identifiants sont uniques dans chaque registre. Les créneaux contigus sont autorisés et les chevauchements refusés. Une réservation peut contenir plusieurs vols ; si un vol est annulé, les réservations qui le contiennent sont intégralement annulées et leurs places libérées. Les suppressions physiques des vols et réservations sont limitées aux éléments annulés ; les objets référencés ne peuvent pas être supprimés. Les contrôles d'équipage passent par Compagnie. Les registres sont en mémoire ; les réservations peuvent être exportées en CSV. Le menu permet également de modifier les coordonnées, les métadonnées des aéroports et les modèles/capacités des appareils, de consulter un vol ou un rôle et de supprimer un élément sans casser ses relations. Les identifiants et attributs spécifiques aux sous-types restent fixes. Les options 26 et 27 permettent de saisir le bilan d'un vol dont l'heure d'arrivée est passée, puis de consulter le nombre de vols, les passagers transportés, les recettes déclarées en euros et les destinations les plus fréquentées. Un bilan par vol non annulé ; les recettes et les passagers sont saisis manuellement, sans intégration à un système de paiement ou de suivi des embarquements. Les bilans des vols annulés sont exclus du rapport.

## Tests

La [compilation Maven et les 36 tests JUnit](https://github.com/Ngada2/TP.assite/actions/runs/47321949747) sont validés sur main le 4 décembre 2026 : 12 tests de services, 11 tests métier, 4 tests de statistiques, 8 tests CSV/API et 1 test complémentaire d'annulation. Les tests Mockito ne nécessitent pas de serveur HTTP. L'audit de non-régression est décrit dans [docs/AuditTests.md](docs/AuditTests.md).

## Contributions

- Mohamed Ngada NDOYE (`Ngada2`)
- Enzo GAUDIOT (`enzogaudiot`)

Organisation du binôme : travail en parallèle sur les mêmes fonctionnalités, comparaison des solutions, puis ajustements en commun.

Les contributions assistées sont documentées dans [JOURNAL_IA.md](JOURNAL_IA.md).

## API de vols simulée (séance 2)

Dans un terminal à la racine du dépôt :

```sh
cd mock-api
jwebserver -p 8000
```

Le fichier est accessible à l'adresse http://localhost:8000/flight-offers.json. Laisser ce serveur ouvert et lancer le programme dans un autre terminal ou IntelliJ. Choisir l'option 28 et saisir CDG puis FCO : l'offre TO350 est attendue. Une recherche LYS vers PRG donne TO761. Une route absente renvoie une liste vide.

Le client utilise OkHttp pour HTTP et Jackson pour convertir le JSON. L'interface FlightApiClient permet de substituer un faux client lors des tests. FLIGHT_API_URL permet de changer l'adresse du serveur et FLIGHT_API_KEY est facultative ; aucune clé n'est enregistrée dans le dépôt. Le serveur local n'exige aucune clé.

L'option 31 importe les offres dans le planning après saisie d'une durée estimée positive. Enregistrer d'abord les deux aéroports concernés. Les codes déjà présents sont ignorés. Les horaires d'arrivée ainsi calculés sont des estimations, pas des horaires réels.

## Fichiers CSV

Enregistrer les aéroports CDG, FCO, LYS et PRG, puis utiliser l'option 29 avec `exemples/Vols.csv`. L'option 30 exporte une réservation existante dans un fichier CSV en UTF-8. Les lignes déjà enregistrées sont conservées ; une ligne par vol. Utiliser uniquement des données fictives pour la démonstration. Voir [format CSV](docs/ContratCSV.md).

## Limites

Les registres ne sont pas rechargés automatiquement au démarrage. L'export CSV est un historique des écritures, pas une base de données. Le serveur HTTP contient des offres fictives ; les horaires d'arrivée estimés ne sont pas des données commerciales réelles. Le bonus JDBC n'est pas implémenté.
