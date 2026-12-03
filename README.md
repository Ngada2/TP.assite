# Gestion de compagnie aérienne — Groupe 7

Branche d'intégration provisoire pour vérifier ensemble le socle Maven et les services. Elle ne constitue pas une release ni une validation des pull requests.

## Exécution

Prérequis : JDK 21 et Maven.

```sh
mvn compile
java -cp target/classes org.example.Main
mvn test
```

Le programme principal affiche pour l'instant un message de démarrage. Les services de stockage, de consultation, d'annulation et d'affectation sont testés indépendamment du modèle métier.

## État

Les quatre séries autonomes totalisent 34 vérifications réussies sous Java 21. Le lancement avec Maven/JUnit reste à vérifier dans un environnement équipé de Maven.

Le modèle UML, la réservation de vols, la planification, l'équipage et la vérification des chevauchements horaires ne sont pas encore implémentés. La fusion des PR reste à effectuer après revue.

## Contributions

Mohamed Ngada NDOYE (`Ngada2`). Voir `JOURNAL_IA.md` pour le détail des contributions assistées.
