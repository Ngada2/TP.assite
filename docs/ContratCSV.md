# Préparation des tests contrat CSV — séance 2

Format et comportement des fonctions CSV.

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

## Validation

Les aéroports doivent être enregistrés avant l'import. Les lignes invalides et doublons sont ignorés. Une erreur d'accès au fichier est signalée par IOException. L'export ajoute les lignes au fichier existant et échappe les champs contenant des séparateurs ou guillemets. Les tests contrat indépendants restent à intégrer.
