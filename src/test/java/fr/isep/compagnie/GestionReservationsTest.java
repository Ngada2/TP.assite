package fr.isep.compagnie;

public class GestionReservationsTest {
    public static void main(String[] args) {
        StockageCrud<StringBuilder> stockage = new StockageCrud<>();
        StringBuilder reservation = new StringBuilder("CONFIRMEE");
        stockage.ajouter("R1", reservation);
        GestionReservations<StringBuilder> service = new GestionReservations<>(stockage,
                r -> r.replace(0, r.length(), "ANNULEE"));
        if (service.obtenirReservations("R1") != reservation) throw new AssertionError("Recherche");
        if (service.obtenirReservations("R2") != null) throw new AssertionError("Absente");
        if (!service.annulerReservation("R1")) throw new AssertionError("Annulation");
        if (!reservation.toString().equals("ANNULEE")) throw new AssertionError("Statut");
        if (service.annulerReservation("R2")) throw new AssertionError("Annulation absente");
        if (service.obtenirReservations("R1") != reservation) throw new AssertionError("Historique");
        System.out.println("6 verifications reservations reussies");
    }
}
