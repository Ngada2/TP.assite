package fr.isep.compagnie;

import java.util.Arrays;

public class StockageCrudTest {
    private static void verifier(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    public static void main(String[] args) {
        StockageCrud<String> stockage = new StockageCrud<>();
        verifier(stockage.ajouter("V1", "Paris"), "Ajout");
        verifier(!stockage.ajouter("V1", "Lyon"), "Doublon refuse");
        verifier("Paris".equals(stockage.chercher("V1")), "Recherche");
        verifier(stockage.chercher("V9") == null, "Recherche absente");
        verifier(stockage.modifier("V1", "Lyon"), "Modification");
        verifier("Lyon".equals(stockage.chercher("V1")), "Valeur modifiee");
        verifier(!stockage.modifier("V9", "Nice"), "Modification absente");
        verifier(!stockage.ajouter(null, "Nice"), "Identifiant null");
        verifier(!stockage.ajouter(" ", "Nice"), "Identifiant vide");
        verifier(!stockage.ajouter("V2", null), "Valeur null");
        verifier(!stockage.modifier("V1", null), "Modification null");
        verifier(stockage.ajouter("V2", "Nice"), "Deuxieme ajout");
        verifier(stockage.lister().equals(Arrays.asList("Lyon", "Nice")), "Liste");
        stockage.lister().clear();
        verifier(stockage.lister().size() == 2, "Copie defensive");
        verifier(stockage.supprimer("V1"), "Suppression");
        verifier(!stockage.supprimer("V1"), "Suppression absente");
        verifier(stockage.chercher("V1") == null, "Valeur supprimee");
        System.out.println("17 verifications CRUD reussies.");
    }
}
