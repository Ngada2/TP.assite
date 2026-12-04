package fr.isep.compagnie;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.DateTimeException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public final class FichiersCsv {
    private FichiersCsv() {}

    public static List<Vol> importFlights(Compagnie compagnie, Path fichier) throws IOException {
        List<Vol> resultat = new ArrayList<>();
        try (BufferedReader lecteur = Files.newBufferedReader(fichier, StandardCharsets.UTF_8)) {
            String ligne;
            while ((ligne = lecteur.readLine()) != null) {
                String[] champs = ligne.split(";", -1);
                if (champs.length != 7) continue;
                for (int i = 0; i < champs.length; i++) champs[i] = champs[i].trim();
                Aeroport dep = compagnie.obtenirAeroport(champs[1]);
                Aeroport arr = compagnie.obtenirAeroport(champs[2]);
                if (dep == null || arr == null) continue;
                try {
                    LocalDateTime depart = LocalDateTime.parse(champs[3] + "T" + champs[4]);
                    LocalDateTime arrivee = LocalDateTime.parse(champs[5] + "T" + champs[6]);
                    Vol vol = new Vol(champs[0], dep, arr, depart, arrivee);
                    if (compagnie.planifierVol(vol)) resultat.add(vol);
                } catch (IllegalArgumentException | DateTimeException e) {
                    // Ignorer les lignes invalides.
                }
            }
        }
        return resultat;
    }

    public static void saveReservationFile(Path fichier, Reservation reservation) throws IOException {
        if (reservation == null) throw new IllegalArgumentException("Réservation obligatoire");
        boolean entete = !Files.exists(fichier) || Files.size(fichier) == 0;
        try (BufferedWriter writer = Files.newBufferedWriter(fichier, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
            if (entete) {
                writer.write("NumeroReservation;Passeport;Nom;CodeVol;DateReservation;Statut");
                writer.newLine();
            }
            for (Vol vol : reservation.getVols()) {
                writer.write(String.join(";", champ(reservation.getNumeroReservation()),
                        champ(reservation.getPassager().getPasseport()),
                        champ(reservation.getPassager().getNom()), champ(vol.getNumeroVol()),
                        reservation.getDateReservation().toString(), reservation.getStatut()));
                writer.newLine();
            }
        }
    }

    private static String champ(String valeur) {
        if (valeur.contains(";") || valeur.contains("\"") || valeur.contains("\n") || valeur.contains("\r")) {
            return "\"" + valeur.replace("\"", "\"\"") + "\"";
        }
        return valeur;
    }
}
