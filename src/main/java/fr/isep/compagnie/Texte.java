package fr.isep.compagnie;

final class Texte {
    private Texte() {}

    static String exiger(String valeur) {
        if (valeur == null || valeur.isBlank()) {
            throw new IllegalArgumentException("Valeur obligatoire");
        }
        return valeur.trim();
    }
}
