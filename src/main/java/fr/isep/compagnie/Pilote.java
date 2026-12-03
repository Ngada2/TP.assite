package fr.isep.compagnie;

import java.time.LocalDate;

public class Pilote extends Employe {
    private final String licence;
    private final int heuresDeVol;

    public Pilote(String id, String nom, String adresse, String contact,
                  String numero, LocalDate date, String licence, int heures) {
        super(id, nom, adresse, contact, numero, date);
        if (heures < 0) throw new IllegalArgumentException("Heures invalides");
        this.licence = Texte.exiger(licence);
        this.heuresDeVol = heures;
    }

    public String getLicence() { return licence; }
    public int getHeuresDeVol() { return heuresDeVol; }
    @Override public String obtenirRole() { return "Pilote"; }
    public boolean affecterVol(Vol vol) { return vol != null && vol.affecterPilote(this); }
    public Vol obtenirVol(Compagnie compagnie, String numero) { return compagnie.obtenirVol(numero); }
}
