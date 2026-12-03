package fr.isep.compagnie;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Avion {
    private final String immatriculation;
    private String modele;
    private int capacite;
    private final List<Vol> vols = new ArrayList<>();

    public Avion(String immatriculation, String modele, int capacite) {
        if (capacite <= 0) throw new IllegalArgumentException("Capacité invalide");
        this.immatriculation = Texte.exiger(immatriculation);
        this.modele = Texte.exiger(modele);
        this.capacite = capacite;
    }

    public String getImmatriculation() { return immatriculation; }
    public String getModele() { return modele; }
    public int getCapacite() { return capacite; }
    public List<Vol> getVols() { return new ArrayList<>(vols); }

    public boolean verifierDisponibilite(LocalDateTime depart, LocalDateTime arrivee) {
        return verifierDisponibilite(depart, arrivee, null);
    }

    boolean verifierDisponibilite(LocalDateTime depart, LocalDateTime arrivee, Vol ignore) {
        if (depart == null || arrivee == null || !depart.isBefore(arrivee)) return false;
        for (Vol vol : vols) {
            if (vol != ignore && !vol.estAnnule()
                    && depart.isBefore(vol.getDateHeureArrivee())
                    && vol.getDateHeureDepart().isBefore(arrivee)) return false;
        }
        return true;
    }

    public boolean modifierInfos(String modele, int capacite) {
        if (capacite <= 0) return false;
        for (Vol vol : vols) {
            if (!vol.estAnnule() && vol.listingPassager().size() > capacite) return false;
        }
        try {
            this.modele = Texte.exiger(modele);
            this.capacite = capacite;
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    public boolean affecterVol(Vol vol) {
        return vol != null && vol.affecterAvion(this);
    }

    void ajouterVol(Vol vol) { if (!vols.contains(vol)) vols.add(vol); }
    void retirerVol(Vol vol) { vols.remove(vol); }
}
