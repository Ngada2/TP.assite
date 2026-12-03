package fr.isep.compagnie;

public abstract class Personne {
    private final String identifiant;
    private String nom;
    private String adresse;
    private String contact;

    protected Personne(String identifiant, String nom, String adresse, String contact) {
        this.identifiant = Texte.exiger(identifiant);
        this.nom = Texte.exiger(nom);
        this.adresse = Texte.exiger(adresse);
        this.contact = Texte.exiger(contact);
    }

    public String getIdentifiant() { return identifiant; }
    public String getNom() { return nom; }
    public String getAdresse() { return adresse; }
    public String getContact() { return contact; }
    public boolean modifierInfos(String nom, String adresse, String contact) {
        try {
            String n = Texte.exiger(nom);
            String a = Texte.exiger(adresse);
            String c = Texte.exiger(contact);
            this.nom = n;
            this.adresse = a;
            this.contact = c;
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    public String obtenirInfos() {
        return identifiant + " - " + nom + " - " + adresse + " - " + contact;
    }
}
