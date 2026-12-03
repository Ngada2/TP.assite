package fr.isep.compagnie;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Reservation {
    private final String numeroReservation;
    private final LocalDate dateReservation;
    private final Passager passager;
    private final List<Vol> vols;
    private String statut = "CONFIRMEE";

    Reservation(String numero, Passager passager, List<Vol> vols) {
        this.numeroReservation = Texte.exiger(numero);
        this.dateReservation = LocalDate.now();
        this.passager = Objects.requireNonNull(passager);
        this.vols = new ArrayList<>(vols);
    }

    public String getNumeroReservation() { return numeroReservation; }
    public LocalDate getDateReservation() { return dateReservation; }
    public Passager getPassager() { return passager; }
    public List<Vol> getVols() { return new ArrayList<>(vols); }
    public String getStatut() { return statut; }
    public boolean estAnnulee() { return statut.equals("ANNULEE"); }
    public boolean confirmerReservation() { return !estAnnulee(); }

    public boolean annulerReservation(Compagnie compagnie) {
        return compagnie.annulerReservation(numeroReservation);
    }

    public boolean modifierReservation(Compagnie compagnie, List<String> numeros) {
        return compagnie.modifierReservation(numeroReservation, numeros);
    }

    void remplacerVols(List<Vol> nouveaux) {
        vols.clear();
        vols.addAll(nouveaux);
    }

    void marquerAnnulee() { statut = "ANNULEE"; }
    @Override public String toString() {
        return numeroReservation + " - " + passager.getNom() + " - " + statut + " - " + vols;
    }
}
