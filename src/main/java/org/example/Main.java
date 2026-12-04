package org.example;

import fr.isep.compagnie.*;
import java.math.BigDecimal;
import java.io.IOException;
import java.nio.file.Path;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Compagnie c = new Compagnie();
        RapportStatistiques rapport = new RapportStatistiques(c);
        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n--- Gestion de compagnie aérienne ---");
                System.out.println("1. Ajouter un aéroport | 2. Ajouter un avion");
                System.out.println("3. Ajouter un passager | 4. Ajouter un pilote | 5. Ajouter personnel cabine");
                System.out.println("6. Planifier un vol | 7. Affecter un avion | 8. Affecter un équipage");
                System.out.println("9. Réserver | 10. Consulter une réservation | 11. Annuler une réservation");
                System.out.println("12. Lister les vols | 13. Annuler un vol | 14. Planning du jour choisi");
                System.out.println("15. Lister les personnes | 16. Lister les réservations");
                System.out.println("17. Modifier horaires | 18. Modifier réservation | 19. Lister avions/aéroports");
                System.out.println("20. Modifier personne | 21. Modifier aéroport | 22. Modifier avion");
                System.out.println("23. Supprimer un élément | 24. Consulter un vol | 25. Consulter un rôle");
                System.out.println("26. Enregistrer un bilan de vol | 27. Statistiques");
                System.out.println("28. Rechercher des offres de vols (API)");
                System.out.println("29. Importer les vols CSV | 30. Exporter une réservation CSV");
                System.out.println("31. Importer les vols depuis l’API");
                System.out.println("0. Quitter");
                if (!sc.hasNextLine()) break;
                String choix = sc.nextLine().trim();
                if (choix.equals("0")) break;
                try {
                    switch (choix) {
                        case "1" -> resultat(c.ajouterAeroport(new Aeroport(lire(sc,"Code"), lire(sc,"Nom"),
                                lire(sc,"Ville"), lire(sc,"Description"))));
                        case "2" -> resultat(c.ajouterAvion(new Avion(lire(sc,"Immatriculation"), lire(sc,"Modèle"),
                                Integer.parseInt(lire(sc,"Capacité")))));
                        case "3" -> resultat(c.ajouterPersonne(new Passager(lire(sc,"Identifiant"), lire(sc,"Nom"),
                                lire(sc,"Adresse"), lire(sc,"Contact"), lire(sc,"Passeport"))));
                        case "4" -> resultat(c.ajouterPersonne(new Pilote(lire(sc,"Identifiant"), lire(sc,"Nom"),
                                lire(sc,"Adresse"), lire(sc,"Contact"), lire(sc,"Numéro employé"),
                                LocalDate.parse(lire(sc,"Date embauche AAAA-MM-JJ")), lire(sc,"Licence"),
                                Integer.parseInt(lire(sc,"Heures de vol")))));
                        case "5" -> resultat(c.ajouterPersonne(new PersonnelCabine(lire(sc,"Identifiant"), lire(sc,"Nom"),
                                lire(sc,"Adresse"), lire(sc,"Contact"), lire(sc,"Numéro employé"),
                                LocalDate.parse(lire(sc,"Date embauche AAAA-MM-JJ")), lire(sc,"Qualification"))));
                        case "6" -> {
                            String numero = lire(sc,"Numéro de vol");
                            Aeroport origine = c.obtenirAeroport(lire(sc,"Code origine"));
                            Aeroport destination = c.obtenirAeroport(lire(sc,"Code destination"));
                            if (origine == null || destination == null) {
                                System.out.println("Aéroport inconnu"); break;
                            }
                            resultat(c.planifierVol(new Vol(numero, origine, destination, dateHeure(sc,"Départ"), dateHeure(sc,"Arrivée"))));
                        }
                        case "7" -> resultat(c.affecterAvion(lire(sc,"Numéro de vol")));
                        case "8" -> resultat(c.affecterEquipage(lire(sc,"Numéro de vol"),
                                lire(sc,"Identifiant pilote"), liste(sc,"Identifiants cabine séparés par des virgules")));
                        case "9" -> afficher(c.reserverVol(lire(sc,"Numéro réservation"), lire(sc,"Identifiant passager"),
                                liste(sc,"Numéros de vols séparés par des virgules")));
                        case "10" -> afficher(c.obtenirReservations(lire(sc,"Numéro réservation")));
                        case "11" -> resultat(c.annulerReservation(lire(sc,"Numéro réservation")));
                        case "12" -> c.listerVols().forEach(System.out::println);
                        case "13" -> resultat(c.annulerVol(lire(sc,"Numéro de vol")));
                        case "14" -> c.planning(LocalDate.parse(lire(sc,"Date AAAA-MM-JJ"))).forEach(System.out::println);
                        case "15" -> c.listerPersonnes().forEach(p -> System.out.println(p.obtenirInfos()));
                        case "16" -> c.listerReservations().forEach(System.out::println);
                        case "17" -> resultat(c.modifierVol(lire(sc,"Numéro de vol"), dateHeure(sc,"Départ"), dateHeure(sc,"Arrivée")));
                        case "18" -> resultat(c.modifierReservation(lire(sc,"Numéro réservation"),
                                liste(sc,"Numéros de vols séparés par des virgules")));
                        case "19" -> {
                            c.listerAvions().forEach(a -> System.out.println(a.getImmatriculation()+" - "+a.getModele()+" - "+a.getCapacite()));
                            c.listerAeroports().forEach(System.out::println);
                        }
                        case "20" -> resultat(c.modifierPersonne(lire(sc,"Identifiant"), lire(sc,"Nom"),
                                lire(sc,"Adresse"), lire(sc,"Contact")));
                        case "21" -> resultat(c.modifierAeroport(lire(sc,"Code"), lire(sc,"Nom"),
                                lire(sc,"Ville"), lire(sc,"Description")));
                        case "22" -> resultat(c.modifierAvion(lire(sc,"Immatriculation"), lire(sc,"Modèle"),
                                Integer.parseInt(lire(sc,"Capacité"))));
                        case "23" -> {
                            String type = lire(sc,"Type : personne, aeroport, avion, vol ou reservation");
                            String id = lire(sc,"Identifiant");
                            resultat(switch (type) {
                                case "personne" -> c.supprimerPersonne(id);
                                case "aeroport" -> c.supprimerAeroport(id);
                                case "avion" -> c.supprimerAvion(id);
                                case "vol" -> c.supprimerVol(id);
                                case "reservation" -> c.supprimerReservation(id);
                                default -> false;
                            });
                        }
                        case "24" -> afficher(c.obtenirVol(lire(sc,"Numéro de vol")));
                        case "25" -> afficher(c.obtenirRole(lire(sc,"Numéro employé")));
                        case "26" -> resultat(rapport.enregistrerBilan(lire(sc,"Numéro de vol"),
                                Integer.parseInt(lire(sc,"Passagers transportés")),
                                new BigDecimal(lire(sc,"Recettes en EUR (point décimal)"))));
                        case "27" -> rapport.afficher();
                        case "28" -> {
                            String origine = lire(sc, "Code origine (ex. CDG)");
                            String destination = lire(sc, "Code destination (ex. FCO)");
                            try {
                                List<OffreVol> offres = c.rechercherOffres(origine, destination);
                                if (offres.isEmpty()) System.out.println("Aucune offre trouvée.");
                                for (OffreVol offre : offres) {
                                    System.out.println(offre.code() + " : " + offre.origine() + " -> "
                                            + offre.destination() + " | " + offre.depart()
                                            + " | " + offre.prix() + " EUR");
                                }
                            } catch (IOException e) {
                                System.out.println("Erreur API : " + e.getMessage());
                            }
                        }
                        case "29" -> {
                            List<Vol> importes = c.importFlights(Path.of(lire(sc, "Chemin CSV")));
                            System.out.println(importes.size() + " vol(s) importé(s).");
                            importes.forEach(System.out::println);
                        }
                        case "30" -> {
                            Reservation r = c.obtenirReservations(lire(sc, "Numéro réservation"));
                            if (r == null) {
                                System.out.println("Réservation inconnue.");
                                break;
                            }
                            c.saveReservationFile(Path.of(lire(sc, "Fichier CSV de destination")), r);
                            System.out.println("Réservation exportée.");
                        }
                        case "31" -> {
                            String origine = lire(sc, "Code origine");
                            String destination = lire(sc, "Code destination");
                            long minutes = Long.parseLong(lire(sc, "Durée estimée en minutes"));
                            List<Vol> importes = c.importerVolsDepuisApi(origine, destination,
                                    Duration.ofMinutes(minutes));
                            System.out.println(importes.size() + " vol(s) importé(s).");
                            importes.forEach(System.out::println);
                        }
                        default -> System.out.println("Choix inconnu.");
                    }
                } catch (IOException e) {
                    System.out.println("Erreur de lecture/écriture : " + e.getMessage());
                } catch (RuntimeException e) {
                    if (!sc.hasNextLine()) break;
                    System.out.println("Saisie invalide : " + e.getMessage());
                }
            }
        }
    }

    private static String lire(Scanner sc, String message) {
        System.out.print(message + " : ");
        return sc.nextLine().trim();
    }
    private static LocalDateTime dateHeure(Scanner sc, String message) {
        return LocalDateTime.parse(lire(sc,message+" AAAA-MM-JJTHH:MM"));
    }
    private static List<String> liste(Scanner sc, String message) {
        return Arrays.stream(lire(sc,message).split(",")).map(String::trim).toList();
    }
    private static void resultat(boolean ok) {
        System.out.println(ok ? "Opération réussie." : "Opération refusée.");
    }
    private static void afficher(Object o) {
        System.out.println(o == null ? "Introuvable ou opération refusée." : o);
    }
}
