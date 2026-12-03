package fr.isep.compagnie;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RapportStatistiquesTest {
    private Compagnie c;
    private RapportStatistiques rapport;

    @BeforeEach
    void initialiser() {
        c = new Compagnie();
        Aeroport a = new Aeroport("CDG", "Paris", "Paris", "Aéroport");
        Aeroport b = new Aeroport("LYS", "Lyon", "Lyon", "Aéroport");
        c.ajouterAeroport(a);
        c.ajouterAeroport(b);
        c.ajouterAvion(new Avion("F-A1", "A320", 180));
        LocalDateTime t = LocalDateTime.now().minusDays(2);
        c.planifierVol(new Vol("V1", a, b, t, t.plusHours(1)));
        c.planifierVol(new Vol("V2", b, a, t.plusHours(2), t.plusHours(3)));
        c.planifierVol(new Vol("V3", a, b, t.plusDays(5), t.plusDays(5).plusHours(1)));
        c.affecterAvion("V1");
        c.affecterAvion("V2");
        c.affecterAvion("V3");
        rapport = new RapportStatistiques(c);
    }

    @Test void rapportVide() {
        assertEquals(3, rapport.nombreVols());
        assertEquals(0, rapport.nombreVolsAvecBilan());
        assertEquals(0, rapport.passagersTransportes());
        assertEquals(BigDecimal.ZERO, rapport.revenusGeneres());
        assertTrue(rapport.destinationsPopulaires().isEmpty());
    }

    @Test void agregationEtClassement() {
        assertTrue(rapport.enregistrerBilan("V1", 25, new BigDecimal("1250.50")));
        assertTrue(rapport.enregistrerBilan("V2", 40, new BigDecimal("2000.25")));
        assertEquals(2, rapport.nombreVolsAvecBilan());
        assertEquals(65, rapport.passagersTransportes());
        assertEquals(new BigDecimal("3250.75"), rapport.revenusGeneres());
        assertEquals(List.of("CDG", "LYS"), List.copyOf(rapport.destinationsPopulaires().keySet()));
    }

    @Test void refuseBilansInvalidesEtDoublons() {
        assertFalse(rapport.enregistrerBilan("INCONNU", 1, BigDecimal.ONE));
        assertFalse(rapport.enregistrerBilan("V3", 1, BigDecimal.ONE));
        assertFalse(rapport.enregistrerBilan("V1", 181, BigDecimal.ONE));
        assertFalse(rapport.enregistrerBilan("V1", -1, BigDecimal.ONE));
        assertFalse(rapport.enregistrerBilan("V1", 1, new BigDecimal("-1")));
        assertTrue(rapport.enregistrerBilan("V1", 10, BigDecimal.TEN));
        assertFalse(rapport.enregistrerBilan("V1", 20, BigDecimal.TEN));
        assertEquals(10, rapport.passagersTransportes());
    }

    @Test void annulationExclueDuRapport() {
        assertTrue(rapport.enregistrerBilan("V1", 20, BigDecimal.TEN));
        assertTrue(c.annulerVol("V1"));
        assertEquals(1, rapport.nombreVolsAnnules());
        assertEquals(0, rapport.nombreVolsAvecBilan());
        assertEquals(0, rapport.passagersTransportes());
        assertFalse(rapport.enregistrerBilan("V1", 20, BigDecimal.TEN));
    }
}
