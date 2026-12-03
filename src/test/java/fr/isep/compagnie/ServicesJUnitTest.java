package fr.isep.compagnie;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ServicesJUnitTest {
    @Test
    void stockageCrud() {
        StockageCrudTest.main(new String[0]);
    }

    @Test
    void gestionReservations() {
        GestionReservationsTest.main(new String[0]);
    }

    @Test
    void gestionVols() {
        GestionVolsTest.main(new String[0]);
    }

    @Test
    void affectationAvion() {
        AffectationAvionTest.main(new String[0]);
    }

    @Test
    void listeVideAuDepart() {
        StockageCrud<String> stockage = new StockageCrud<>();
        assertTrue(stockage.lister().isEmpty());
        assertNull(stockage.chercher("V1"));
        assertFalse(stockage.supprimer("V1"));
    }

    @Test
    void modifierConserveOrdreInsertion() {
        StockageCrud<String> stockage = new StockageCrud<>();
        stockage.ajouter("V1", "Paris");
        stockage.ajouter("V2", "Lyon");
        stockage.modifier("V1", "Nice");
        assertEquals(List.of("Nice", "Lyon"), stockage.lister());
    }

    @Test
    void suppressionPuisNouvelAjout() {
        StockageCrud<String> stockage = new StockageCrud<>();
        assertTrue(stockage.ajouter("V1", "Paris"));
        assertTrue(stockage.supprimer("V1"));
        assertTrue(stockage.ajouter("V1", "Nice"));
        assertEquals("Nice", stockage.chercher("V1"));
    }

    @Test
    void reservationAbsenteNeDeclenchePasAnnulation() {
        StockageCrud<String> stockage = new StockageCrud<>();
        List<String> annulations = new ArrayList<>();
        GestionReservations<String> service = new GestionReservations<>(stockage, annulations::add);
        assertFalse(service.annulerReservation("R9"));
        assertTrue(annulations.isEmpty());
    }

    @Test
    void volAbsentNeDeclenchePasAnnulation() {
        StockageCrud<String> stockage = new StockageCrud<>();
        List<String> annulations = new ArrayList<>();
        GestionVols<String> service = new GestionVols<>(stockage, annulations::add);
        assertFalse(service.annulerVol("V9"));
        assertTrue(annulations.isEmpty());
    }

    @Test
    void premierAvionDisponibleEstChoisi() {
        StringBuilder vol = new StringBuilder();
        assertTrue(AffectationAvion.affecterVol(vol, List.of("A1", "A2", "A3"),
                (avion, v) -> !avion.equals("A1"), (v, avion) -> v.append(avion)));
        assertEquals("A2", vol.toString());
    }

    @Test
    void avionNullEstIgnore() {
        StringBuilder vol = new StringBuilder();
        assertTrue(AffectationAvion.affecterVol(vol, Arrays.asList(null, "A1"),
                (avion, v) -> true, (v, avion) -> v.append(avion)));
        assertEquals("A1", vol.toString());
    }

    @Test
    void volNullRefuse() {
        assertFalse(AffectationAvion.affecterVol((StringBuilder) null, List.of("A1"),
                (avion, v) -> true, (v, avion) -> fail("Aucune affectation attendue")));
    }
}
