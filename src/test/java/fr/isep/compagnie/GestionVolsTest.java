package fr.isep.compagnie;

public class GestionVolsTest {
    public static void main(String[] args) {
        StockageCrud<StringBuilder> stockage = new StockageCrud<>();
        StringBuilder vol = new StringBuilder("PLANIFIE");
        stockage.ajouter("V1", vol);
        GestionVols<StringBuilder> service = new GestionVols<>(stockage,
                v -> v.replace(0, v.length(), "ANNULE"));
        if (service.obtenirVol("V1") != vol) throw new AssertionError("Recherche");
        if (service.obtenirVol("V2") != null) throw new AssertionError("Absent");
        if (!service.annulerVol("V1")) throw new AssertionError("Annulation");
        if (!vol.toString().equals("ANNULE")) throw new AssertionError("Etat");
        if (service.annulerVol("V2")) throw new AssertionError("Annulation absente");
        if (service.obtenirVol("V1") != vol) throw new AssertionError("Historique");
        System.out.println("6 verifications vols reussies");
    }
}
