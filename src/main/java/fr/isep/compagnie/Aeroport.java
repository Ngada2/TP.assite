package fr.isep.compagnie;

public class Aeroport {
    private final String code;
    private final String nom;
    private final String ville;
    private final String description;

    public Aeroport(String code, String nom, String ville, String description) {
        this.code = Texte.exiger(code);
        this.nom = Texte.exiger(nom);
        this.ville = Texte.exiger(ville);
        this.description = Texte.exiger(description);
    }

    public String getCode() { return code; }
    public String getNom() { return nom; }
    public String getVille() { return ville; }
    public String getDescription() { return description; }
    public boolean affecterVol(Vol vol) {
        return vol != null && (vol.getOrigine() == this || vol.getDestination() == this);
    }
    @Override public String toString() { return code + " - " + ville; }
}
