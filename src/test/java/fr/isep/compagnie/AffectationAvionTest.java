package fr.isep.compagnie;

import java.util.List;

public class AffectationAvionTest {
    public static void main(String[] args) {
        StringBuilder vol = new StringBuilder();
        List<String> avions = List.of("A1", "A2", "A3");
        if (!AffectationAvion.affecterVol(vol, avions, (a, v) -> a.equals("A2"),
                (v, a) -> v.append(a))) throw new AssertionError("Affectation");
        if (!vol.toString().equals("A2")) throw new AssertionError("Choix avion");
        if (AffectationAvion.affecterVol(vol, avions, (a, v) -> false,
                (v, a) -> v.append(a))) throw new AssertionError("Aucun disponible");
        if (!vol.toString().equals("A2")) throw new AssertionError("Pas de modification");
        if (AffectationAvion.affecterVol(vol, List.<String>of(), (a, v) -> true,
                (v, a) -> v.append(a))) throw new AssertionError("Liste vide");
        System.out.println("5 verifications affectation reussies");
    }
}
