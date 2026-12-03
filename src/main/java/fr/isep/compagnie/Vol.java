package fr.isep.compagnie;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Vol {
    private final String numeroVol;
    private final Aeroport origine;
    private final Aeroport destination;
    private LocalDateTime dateHeureDepart;
    private LocalDateTime dateHeureArrivee;
    private String etat = "PLANIFIE";
    private Avion avion;
    private Pilote pilote;
    private final List<PersonnelCabine> cabine = new ArrayList<>();
    private final List<Passager> passagers = new ArrayList<>();

    public Vol(String numero, Aeroport origine, Aeroport destination,
               LocalDateTime depart, LocalDateTime arrivee) {
        this.numeroVol = Texte.exiger(numero);
        this.origine = Objects.requireNonNull(origine);
        this.destination = Objects.requireNonNull(destination);
        if (origine.getCode().equals(destination.getCode()) || depart == null
                || arrivee == null || !depart.isBefore(arrivee)) {
            throw new IllegalArgumentException("Trajet ou horaires invalides");
        }
        this.dateHeureDepart = depart;
        this.dateHeureArrivee = arrivee;
    }

    public String getNumeroVol() { return numeroVol; }
    public Aeroport getOrigine() { return origine; }
    public Aeroport getDestination() { return destination; }
    public LocalDateTime getDateHeureDepart() { return dateHeureDepart; }
    public LocalDateTime getDateHeureArrivee() { return dateHeureArrivee; }
    public String getEtat() { return etat; }
    public Avion getAvion() { return avion; }
    public Pilote getPilote() { return pilote; }
    public List<PersonnelCabine> getCabine() { return new ArrayList<>(cabine); }
    public List<Passager> listingPassager() { return new ArrayList<>(passagers); }
    public boolean estAnnule() { return etat.equals("ANNULE"); }
    public boolean equipageComplet() { return pilote != null && !cabine.isEmpty(); }

    public boolean affecterAvion(Avion nouvelAvion) {
        if (estAnnule() || nouvelAvion == null || nouvelAvion.getCapacite() < passagers.size()
                || !nouvelAvion.verifierDisponibilite(dateHeureDepart, dateHeureArrivee, this)) return false;
        if (avion != null) avion.retirerVol(this);
        avion = nouvelAvion;
        avion.ajouterVol(this);
        return true;
    }

    boolean affecterPilote(Pilote p) {
        if (estAnnule() || p == null) return false;
        pilote = p;
        return true;
    }

    boolean ajouterCabine(PersonnelCabine p) {
        return !estAnnule() && p != null && !cabine.contains(p) && cabine.add(p);
    }

    void remplacerEquipage(Pilote p, List<PersonnelCabine> equipe) {
        pilote = p;
        cabine.clear();
        cabine.addAll(equipe);
    }

    public boolean modifierVol(LocalDateTime depart, LocalDateTime arrivee) {
        if (estAnnule() || depart == null || arrivee == null || !depart.isBefore(arrivee)
                || (avion != null && !avion.verifierDisponibilite(depart, arrivee, this))) return false;
        dateHeureDepart = depart;
        dateHeureArrivee = arrivee;
        return true;
    }

    public boolean planifierVol(Compagnie compagnie) { return compagnie.planifierVol(this); }
    public boolean annulerVol(Compagnie compagnie) { return compagnie.annulerVol(numeroVol); }
    void marquerAnnule() { etat = "ANNULE"; }

    boolean peutReserver(Passager p) {
        return !estAnnule() && avion != null && passagers.size() < avion.getCapacite()
                && !passagers.contains(p);
    }

    void ajouterPassager(Passager p) { passagers.add(p); }
    void retirerPassager(Passager p) { passagers.remove(p); }
    @Override public String toString() {
        return numeroVol + " : " + origine.getCode() + " -> " + destination.getCode()
                + " | " + dateHeureDepart + " | " + etat;
    }
}
