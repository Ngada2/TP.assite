package fr.isep.compagnie;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CompagnieTest {
    private Compagnie c;
    private Aeroport a, b;
    private Avion avion;
    private Passager p, q;
    private Vol v1, v2, conflit;
    private LocalDateTime t;

    @BeforeEach
    void initialiser() {
        c = new Compagnie();
        a = new Aeroport("CDG", "Charles de Gaulle", "Paris", "Aéroport");
        b = new Aeroport("LYS", "Saint-Exupéry", "Lyon", "Aéroport");
        c.ajouterAeroport(a);
        c.ajouterAeroport(b);
        avion = new Avion("F-A1", "A320", 1);
        c.ajouterAvion(avion);
        p = new Passager("P1", "Alice", "Paris", "contact1", "PP1");
        q = new Passager("P2", "Bob", "Lyon", "contact2", "PP2");
        c.ajouterPersonne(p);
        c.ajouterPersonne(q);
        t = LocalDateTime.of(2027, 1, 1, 10, 0);
        v1 = new Vol("V1", a, b, t, t.plusHours(2));
        v2 = new Vol("V2", b, a, t.plusHours(2), t.plusHours(4));
        conflit = new Vol("V3", a, b, t.plusHours(1), t.plusHours(3));
        assertTrue(c.planifierVol(List.of(v1,v2,conflit)));
    }

    @Test void chevauchementEtLimites() {
        assertTrue(c.affecterAvion("V1"));
        assertTrue(c.affecterAvion("V2"));
        assertFalse(c.affecterAvion("V3"));
        assertFalse(c.modifierVol("V2", t.plusHours(1), t.plusHours(4)));
        assertSame(avion, v1.getAvion());
    }

    @Test void reservationMultipleEtCapacite() {
        assertTrue(c.affecterAvion("V1"));
        assertTrue(c.affecterAvion("V2"));
        Reservation r = p.reserverVol(c,"R1",List.of("V1","V2"));
        assertNotNull(r);
        assertEquals(2, r.getVols().size());
        assertNull(q.reserverVol(c,"R2",List.of("V1")));
        assertNull(p.reserverVol(c,"R3",List.of("V1")));
        assertTrue(p.annulerReservation(c,"R1"));
        assertEquals("ANNULEE", r.getStatut());
        assertTrue(v1.listingPassager().isEmpty());
        assertTrue(v2.listingPassager().isEmpty());
        assertNotNull(q.reserverVol(c,"R2",List.of("V1")));
    }

    @Test void reservationInvalideSansEffet() {
        c.affecterAvion("V1");
        assertNull(p.reserverVol(c,"R1",List.of("V1","INCONNU")));
        assertTrue(v1.listingPassager().isEmpty());
        assertNull(p.reserverVol(c,"R1",List.of("V1","V1")));
        assertTrue(c.listerReservations().isEmpty());
    }

    @Test void annulationVolLibereLesPlaces() {
        c.affecterAvion("V1");
        c.affecterAvion("V2");
        Reservation r = p.reserverVol(c,"R1",List.of("V1","V2"));
        assertTrue(c.annulerVol("V1"));
        assertTrue(r.estAnnulee());
        assertTrue(v2.listingPassager().isEmpty());
        assertFalse(c.annulerVol("V1"));
        assertFalse(c.affecterAvion("V1"));
    }

    @Test void modifierReservation() {
        c.affecterAvion("V1");
        c.affecterAvion("V2");
        Reservation r = p.reserverVol(c,"R1",List.of("V1"));
        assertTrue(c.modifierReservation("R1",List.of("V2")));
        assertTrue(v1.listingPassager().isEmpty());
        assertEquals(List.of(p),v2.listingPassager());
        assertEquals(List.of(v2),r.getVols());
    }

    @Test void equipageEtRole() {
        LocalDate date = LocalDate.of(2020,1,1);
        c.ajouterPersonne(new Pilote("E1","Paul","Paris","contact","EMP1",date,"LIC",500));
        c.ajouterPersonne(new PersonnelCabine("E2","Eva","Paris","contact","EMP2",date,"Cabine"));
        assertEquals("Pilote",c.obtenirRole("EMP1"));
        assertFalse(c.affecterEquipage("V1","E1",List.of()));
        assertTrue(c.affecterEquipage("V1","E1",List.of("E2")));
        assertTrue(v1.equipageComplet());
        assertFalse(c.affecterEquipage("V3","E1",List.of("E2")));
        assertTrue(c.affecterEquipage("V2","E1",List.of("E2")));
    }

    @Test void planningEtDoublons() {
        assertFalse(c.planifierVol(v1));
        assertEquals(List.of(v1,conflit,v2),c.planning(t.toLocalDate()));
        assertFalse(c.ajouterPersonne(p));
        assertFalse(c.supprimerAeroport("CDG"));
    }

    @Test void modificationMetadonnees() {
        assertTrue(c.modifierPersonne("P1","Alice Martin","Lyon","contact3"));
        assertEquals("Alice Martin",p.getNom());
        assertFalse(c.modifierPersonne("P1","Nouveau","","contact3"));
        assertEquals("Alice Martin",p.getNom());
        assertTrue(c.modifierAeroport("CDG","Paris CDG","Paris","Terminal"));
        assertEquals("Paris CDG",a.getNom());
        assertTrue(c.modifierAvion("F-A1","A321",2));
        c.affecterAvion("V1");
        assertNotNull(p.reserverVol(c,"R1",List.of("V1")));
        assertNotNull(q.reserverVol(c,"R2",List.of("V1")));
        assertFalse(c.modifierAvion("F-A1","A321",1));
        assertEquals(2,avion.getCapacite());
    }

    @Test void suppressionRespecteLesRelations() {
        c.affecterAvion("V1");
        p.reserverVol(c,"R1",List.of("V1"));
        assertFalse(c.supprimerPersonne("P1"));
        assertFalse(c.supprimerVol("V1"));
        assertTrue(c.annulerVol("V1"));
        assertFalse(c.supprimerVol("V1"));
        assertTrue(c.supprimerReservation("R1"));
        assertTrue(c.supprimerVol("V1"));
        assertTrue(c.supprimerPersonne("P1"));
    }

    @Test void remplacementEquipageLibereAncienMembre() {
        LocalDate date = LocalDate.of(2020,1,1);
        c.ajouterPersonne(new Pilote("E1","Paul","Paris","contact","EMP1",date,"LIC",500));
        c.ajouterPersonne(new Pilote("E3","Tom","Paris","contact","EMP3",date,"LIC",500));
        c.ajouterPersonne(new PersonnelCabine("E2","Eva","Paris","contact","EMP2",date,"Cabine"));
        c.ajouterPersonne(new PersonnelCabine("E4","Mia","Paris","contact","EMP4",date,"Cabine"));
        assertTrue(c.affecterEquipage("V1","E1",List.of("E2")));
        assertTrue(c.affecterEquipage("V1","E3",List.of("E4")));
        assertEquals(1,v1.getCabine().size());
        assertTrue(c.affecterEquipage("V3","E1",List.of("E2")));
    }

    @Test void validationHoraires() {
        assertThrows(IllegalArgumentException.class, () -> new Vol("V4",a,b,t,t));
        assertThrows(IllegalArgumentException.class, () -> new Avion("X","A320",0));
    }
}
