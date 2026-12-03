package fr.isep.compagnie;

import java.util.Objects;
import java.util.function.Consumer;

public class GestionReservations<T> {
    private final StockageCrud<T> reservations;
    private final Consumer<T> annulation;

    public GestionReservations(StockageCrud<T> reservations, Consumer<T> annulation) {
        this.reservations = Objects.requireNonNull(reservations);
        this.annulation = Objects.requireNonNull(annulation);
    }

    public T obtenirReservations(String numeroReservation) {
        return reservations.chercher(numeroReservation);
    }

    public boolean annulerReservation(String numeroReservation) {
        T reservation = obtenirReservations(numeroReservation);
        if (reservation == null) {
            return false;
        }
        annulation.accept(reservation);
        return true;
    }
}
