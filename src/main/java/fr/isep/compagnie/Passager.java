package fr.isep.compagnie;

import java.util.List;

public class Passager extends Personne {
    private final String passeport;

    public Passager(String id, String nom, String adresse, String contact, String passeport) {
        super(id, nom, adresse, contact);
        this.passeport = Texte.exiger(passeport);
    }

    public String getPasseport() { return passeport; }

    public Reservation reserverVol(Compagnie compagnie, String numero, List<String> vols) {
        return compagnie.reserverVol(numero, getIdentifiant(), vols);
    }

    public boolean annulerReservation(Compagnie compagnie, String numero) {
        Reservation r = compagnie.obtenirReservations(numero);
        return r != null && r.getPassager() == this && compagnie.annulerReservation(numero);
    }

    public Reservation obtenirReservations(Compagnie compagnie, String numero) {
        Reservation r = compagnie.obtenirReservations(numero);
        return r != null && r.getPassager() == this ? r : null;
    }
}
