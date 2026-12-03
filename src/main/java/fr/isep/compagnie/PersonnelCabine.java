package fr.isep.compagnie;

import java.time.LocalDate;

public class PersonnelCabine extends Employe {
    private final String qualification;

    public PersonnelCabine(String id, String nom, String adresse, String contact,
                           String numero, LocalDate date, String qualification) {
        super(id, nom, adresse, contact, numero, date);
        this.qualification = Texte.exiger(qualification);
    }

    public String getQualification() { return qualification; }
    @Override public String obtenirRole() { return "Personnel cabine"; }
    public boolean affecterVol(Vol vol) { return vol != null && vol.ajouterCabine(this); }
    public Vol obtenirVol(Compagnie compagnie, String numero) { return compagnie.obtenirVol(numero); }
}
