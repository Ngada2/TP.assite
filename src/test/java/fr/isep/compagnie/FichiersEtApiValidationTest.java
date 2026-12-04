package fr.isep.compagnie;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class FichiersEtApiValidationTest {
    @TempDir Path dossier;
    private FlightApiClient api;
    private Compagnie compagnie;
    private Aeroport cdg, fco;

    @BeforeEach
    void initialiser() {
        api = mock(FlightApiClient.class);
        compagnie = new Compagnie(api);
        cdg = new Aeroport("CDG", "Charles de Gaulle", "Paris", "Aéroport");
        fco = new Aeroport("FCO", "Fiumicino", "Rome", "Aéroport");
        compagnie.ajouterAeroport(cdg);
        compagnie.ajouterAeroport(fco);
    }

    @Test
    void importeLesLignesValidesSansDoublons() throws IOException {
        Path fichier = dossier.resolve("Vols.csv");
        Files.writeString(fichier, """
                Code;Dep;Arriv;Date;Heure;DateArrivee;HeureArrivee
                TO350;CDG;FCO;2026-12-25;10:15;2026-12-25;12:20
                invalide
                TO350;CDG;FCO;2026-12-25;10:15;2026-12-25;12:20
                TO351;FCO;CDG;2026-12-26;09:00;2026-12-26;11:00
                TO352;CDG;FCO;date;09:00;2026-12-26;11:00
                TO353;CDG;XXX;2026-12-26;09:00;2026-12-26;11:00
                TO354;CDG;FCO;2026-12-26;12:00;2026-12-26;11:00
                """);
        List<Vol> vols = compagnie.importFlights(fichier);
        assertEquals(2, vols.size());
        assertEquals("TO350", vols.get(0).getNumeroVol());
        assertSame(cdg, vols.get(0).getOrigine());
        assertEquals(LocalDateTime.of(2026, 12, 25, 12, 20), vols.get(0).getDateHeureArrivee());
        assertEquals(2, compagnie.listerVols().size());
        assertTrue(compagnie.importFlights(fichier).isEmpty());
    }

    @Test
    void fichierVide() throws IOException {
        Path fichier = Files.createFile(dossier.resolve("vide.csv"));
        assertTrue(compagnie.importFlights(fichier).isEmpty());
    }

    @Test
    void fichierAbsent() {
        assertThrows(IOException.class, () -> compagnie.importFlights(dossier.resolve("absent.csv")));
    }

    @Test
    void exportConserveLesLignesEtLesAccents() throws IOException {
        LocalDateTime depart = LocalDateTime.of(2027, 1, 1, 10, 0);
        Vol v1 = new Vol("V1", cdg, fco, depart, depart.plusHours(2));
        Vol v2 = new Vol("V2", fco, cdg, depart.plusHours(3), depart.plusHours(5));
        assertTrue(compagnie.planifierVol(List.of(v1, v2)));
        compagnie.ajouterAvion(new Avion("F-A1", "A320", 10));
        assertTrue(compagnie.affecterAvion("V1"));
        assertTrue(compagnie.affecterAvion("V2"));
        compagnie.ajouterPersonne(new Passager("P1", "Élodie; Martin", "Paris", "contact", "PP1"));
        Reservation r = compagnie.reserverVol("R1", "P1", List.of("V1", "V2"));
        assertNotNull(r);
        Path fichier = dossier.resolve("reservations.csv");
        compagnie.saveReservationFile(fichier, r);
        assertTrue(compagnie.annulerReservation("R1"));
        compagnie.saveReservationFile(fichier, r);
        List<String> lignes = Files.readAllLines(fichier);
        assertEquals(5, lignes.size());
        assertEquals("NumeroReservation;Passeport;Nom;CodeVol;DateReservation;Statut", lignes.get(0));
        assertTrue(lignes.get(1).contains("R1;PP1;\"Élodie; Martin\";V1;"));
        assertTrue(lignes.get(2).endsWith(";CONFIRMEE"));
        assertTrue(lignes.get(4).endsWith(";ANNULEE"));
    }

    @Test
    void importeLesOffresSansReseau() throws IOException {
        when(api.rechercherVols("CDG", "FCO")).thenReturn(List.of(
                new OffreVol("TO350", "CDG", "FCO", "2026-12-25T10:15", 89.0)));
        List<Vol> vols = compagnie.importerVolsDepuisApi("CDG", "FCO", Duration.ofMinutes(125));
        assertEquals(1, vols.size());
        assertEquals("TO350", vols.get(0).getNumeroVol());
        assertEquals(LocalDateTime.of(2026, 12, 25, 12, 20), vols.get(0).getDateHeureArrivee());
        assertSame(vols.get(0), compagnie.obtenirVol("TO350"));
        verify(api).rechercherVols("CDG", "FCO");
        assertTrue(compagnie.importerVolsDepuisApi("CDG", "FCO", Duration.ofMinutes(125)).isEmpty());
    }

    @Test
    void apiIndisponible() throws IOException {
        when(api.rechercherVols("CDG", "FCO")).thenThrow(new IOException("Serveur indisponible"));
        assertThrows(IOException.class, () -> compagnie.importerVolsDepuisApi(
                "CDG", "FCO", Duration.ofHours(2)));
        assertTrue(compagnie.listerVols().isEmpty());
    }

    @Test
    void dureeInvalide() {
        assertThrows(IllegalArgumentException.class, () -> compagnie.importerVolsDepuisApi(
                "CDG", "FCO", Duration.ZERO));
        verifyNoInteractions(api);
    }

    @Test
    void offresInvalidesIgnorees() throws IOException {
        when(api.rechercherVols("CDG", "FCO")).thenReturn(List.of(
                new OffreVol("X1", "CDG", "XXX", "2026-12-25T10:15", 89.0),
                new OffreVol("X2", "CDG", "FCO", "date invalide", 89.0)));
        assertTrue(compagnie.importerVolsDepuisApi("CDG", "FCO", Duration.ofHours(2)).isEmpty());
    }
}
