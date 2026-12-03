package fr.isep.compagnie;

public abstract class Personne {
    private final String identifiant;
    private final String nom;
    private final String adresse;
    private final String contact;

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
    public String obtenirInfos() {
        return identifiant + " - " + nom + " - " + adresse + " - " + contact;
    }
}
