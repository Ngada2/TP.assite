# Gestion de compagnie aérienne — Groupe 7

Branche d'intégration des services Java et de leurs tests.

## Exécution

Prérequis : JDK 21 et Maven.

```sh
mvn compile
java -cp target/classes org.example.Main
mvn test
```

Le programme principal affiche le message de démarrage. Les services de stockage, de consultation, d'annulation et d'affectation sont testés indépendamment du modèle métier.

## Tests

Le [premier build Maven](https://github.com/Ngada2/TP.assite/actions/runs/47158346020) est passé. Les tests couvrent les doublons, les identifiants absents, la conservation de l'ordre d'insertion et la sélection d'un avion disponible. La nouvelle suite de 12 méthodes JUnit doit encore être validée par la CI.

## État du projet

Le modèle UML, la réservation de vols, la planification, l'équipage et la vérification des chevauchements horaires ne sont pas encore implémentés. Les PR sont ouvertes ; aucune release publiée.

## Contributions

Organisation du binôme : travail en parallèle sur les mêmes fonctionnalités, comparaison des solutions, puis ajustements en commun.

Mohamed Ngada NDOYE (`Ngada2`) et Enzo GAUDIOT.

Les contributions assistées sont détaillées dans [JOURNAL_IA.md](JOURNAL_IA.md).
