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

Le [premier build Maven](https://github.com/Ngada2/TP.assite/actions/runs/47158346020) est passé. Les tests couvrent les doublons, les identifiants absents, la conservation de l'ordre d'insertion et la sélection d'un avion disponible. La [suite de 12 méthodes JUnit](https://github.com/Ngada2/TP.assite/actions/runs/47166956093) est validée.

## État du projet

Cette branche regroupe les services génériques. Le modèle UML et les fonctionnalités métier intégrées sont disponibles sur `exemple/modele-complet`. Les PR restent ouvertes ; aucune release n'est publiée.

## Contributions

Organisation du binôme : travail en parallèle sur les mêmes fonctionnalités, comparaison des solutions, puis ajustements en commun.

Mohamed Ngada NDOYE (`Ngada2`) et Enzo GAUDIOT.

Les contributions assistées sont détaillées dans [JOURNAL_IA.md](JOURNAL_IA.md).
