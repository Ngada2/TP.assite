# Préparation des tests contrat CSV — séance 2

Cette branche prépare les signatures et le format des fichiers. Les méthodes ne sont pas encore implémentées.

## Import des vols

`Compagnie.importFlights(Path fichier)` renvoie les nouveaux vols ajoutés au registre de la compagnie. Le fichier est encodé en UTF-8 et séparé par des points-virgules. Les aéroports sont identifiés par leurs codes déjà enregistrés dans la compagnie.

Format proposé pour notre modèle :

```csv
Code;Dep;Arriv;Date;Heure;DateArrivee;HeureArrivee
TO350;CDG;FCO;2026-12-25;10:15;2026-12-25;12:20
```

Le sujet illustre cinq colonnes (code, départ, arrivée, date, heure). Le constructeur Vol du projet exige aussi une heure d'arrivée strictement postérieure au départ. Le format est donc complété par la date et l'heure d'arrivée et des années explicites. Les horaires d'arrivée du fichier d'exemple sont fictifs.

## Sauvegarde des réservations

`Compagnie.saveReservationFile(Path fichier, Reservation reservation)` ajoute les informations d'une réservation au fichier UTF-8 sans effacer les lignes déjà présentes. En-tête proposé : NumeroReservation;Passeport;Nom;CodeVol;DateReservation;Statut. Une ligne par vol de la réservation ; le nom complet est utilisé car le modèle ne distingue pas nom et prénom.

Utiliser des données fictives pour les essais. Ne pas publier des fichiers de passagers réels.

## Travail du binôme

Écrire les tests JUnit de ces méthodes sur une branche dédiée, avant leur implémentation (séance 2, p. 25–26). Vérifier que les résultats attendus correspondent au format retenu. Les signatures sont disponibles dans Compagnie.java pour permettre de compiler les tests. Les tests visant ces deux méthodes échoueront initialement tant qu'elles lèvent UnsupportedOperationException.

La PR de préparation ne doit pas être fusionnée seule comme fonctionnalité terminée.
