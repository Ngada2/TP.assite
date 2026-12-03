package fr.isep.compagnie;

public class Aeroport {
    private final String code;
    private String nom;
    private String ville;
    private String description;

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
    public boolean modifierInfos(String nom, String ville, String description) {
        try {
            String n = Texte.exiger(nom);
            String v = Texte.exiger(ville);
            String d = Texte.exiger(description);
            this.nom = n;
            this.ville = v;
            this.description = d;
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    public boolean affecterVol(Vol vol) {
        return vol != null && (vol.getOrigine() == this || vol.getDestination() == this);
    }
    @Override public String toString() { return code + " - " + ville; }
}
