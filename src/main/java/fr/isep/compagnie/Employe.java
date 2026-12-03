package fr.isep.compagnie;

import java.time.LocalDate;
import java.util.Objects;

public abstract class Employe extends Personne {
    private final String numeroEmploye;
    private final LocalDate dateEmbauche;

    protected Employe(String id, String nom, String adresse, String contact,
                      String numeroEmploye, LocalDate dateEmbauche) {
        super(id, nom, adresse, contact);
        this.numeroEmploye = Texte.exiger(numeroEmploye);
        this.dateEmbauche = Objects.requireNonNull(dateEmbauche);
    }

    public String getNumeroEmploye() { return numeroEmploye; }
    public LocalDate getDateEmbauche() { return dateEmbauche; }
    public abstract String obtenirRole();
}
