package fr.isep.compagnie;

import org.junit.jupiter.api.Test;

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
}
