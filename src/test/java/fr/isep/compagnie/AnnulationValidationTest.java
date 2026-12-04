package fr.isep.compagnie;

import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AnnulationValidationTest {
    @Test
    void annulationInexistanteEtRepetee() {
        Compagnie c = new Compagnie();
        assertFalse(c.annulerReservation("inconnue"));
        Aeroport a = new Aeroport("CDG", "CDG", "Paris", "Aéroport");
        Aeroport b = new Aeroport("FCO", "FCO", "Rome", "Aéroport");
        c.ajouterAeroport(a);
        c.ajouterAeroport(b);
        c.ajouterAvion(new Avion("A1", "A320", 1));
        Passager p = new Passager("P1", "Alice", "Paris", "contact", "PP1");
        Passager q = new Passager("P2", "Bob", "Paris", "contact", "PP2");
        c.ajouterPersonne(p);
        c.ajouterPersonne(q);
        LocalDateTime t = LocalDateTime.of(2027, 1, 1, 10, 0);
        Vol v = new Vol("V1", a, b, t, t.plusHours(2));
        assertTrue(c.planifierVol(v));
        assertTrue(c.affecterAvion("V1"));
        Reservation r = c.reserverVol("R1", "P1", List.of("V1"));
        assertNotNull(r);
        assertTrue(c.annulerReservation("R1"));
        assertTrue(r.estAnnulee());
        assertTrue(v.listingPassager().isEmpty());
        assertNotNull(c.reserverVol("R2", "P2", List.of("V1")));
        assertFalse(c.annulerReservation("R1"));
        assertEquals(List.of(q), v.listingPassager());
    }
}
