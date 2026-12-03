package fr.isep.compagnie;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class RapportStatistiques {
    private final Compagnie compagnie;
    private final Map<Vol, BilanVol> bilans = new LinkedHashMap<>();

    private record BilanVol(int passagers, BigDecimal recettes) {}

    public RapportStatistiques(Compagnie compagnie) {
        this.compagnie = compagnie;
    }

    public boolean enregistrerBilan(String numeroVol, int passagers, BigDecimal recettes) {
        Vol v = compagnie.obtenirVol(numeroVol);
        if (v == null || v.estAnnule() || v.getAvion() == null
                || v.getDateHeureArrivee().isAfter(LocalDateTime.now())
                || passagers < 0 || passagers > v.getAvion().getCapacite()
                || recettes == null || recettes.signum() < 0 || bilans.containsKey(v)) {
            return false;
        }
        bilans.put(v, new BilanVol(passagers, recettes));
        return true;
    }

    public int nombreVols() {
        return compagnie.listerVols().size();
    }

    public int nombreVolsAnnules() {
        int total = 0;
        for (Vol v : compagnie.listerVols()) {
            if (v.estAnnule()) total++;
        }
        return total;
    }

    private List<Vol> volsAvecBilan() {
        List<Vol> resultat = new ArrayList<>();
        for (Vol v : compagnie.listerVols()) {
            if (!v.estAnnule() && bilans.containsKey(v)) resultat.add(v);
        }
        return resultat;
    }

    public int nombreVolsAvecBilan() {
        return volsAvecBilan().size();
    }

    public int passagersTransportes() {
        int total = 0;
        for (Vol v : volsAvecBilan()) total += bilans.get(v).passagers();
        return total;
    }

    public BigDecimal revenusGeneres() {
        BigDecimal total = BigDecimal.ZERO;
        for (Vol v : volsAvecBilan()) total = total.add(bilans.get(v).recettes());
        return total;
    }

    public Map<String, Integer> destinationsPopulaires() {
        Map<String, Integer> compte = new LinkedHashMap<>();
        for (Vol v : volsAvecBilan()) {
            String destination = v.getDestination().getCode();
            compte.put(destination, compte.getOrDefault(destination, 0) + bilans.get(v).passagers());
        }
        List<Map.Entry<String, Integer>> classement = new ArrayList<>(compte.entrySet());
        classement.sort((a, b) -> {
            int comparaison = Integer.compare(b.getValue(), a.getValue());
            return comparaison != 0 ? comparaison : a.getKey().compareTo(b.getKey());
        });
        Map<String, Integer> resultat = new LinkedHashMap<>();
        for (Map.Entry<String, Integer> entree : classement) {
            resultat.put(entree.getKey(), entree.getValue());
        }
        return resultat;
    }

    public void afficher() {
        System.out.println("Vols enregistrés : " + nombreVols());
        System.out.println("Vols annulés : " + nombreVolsAnnules());
        System.out.println("Vols avec bilan déclaré : " + nombreVolsAvecBilan());
        System.out.println("Passagers transportés (déclarés) : " + passagersTransportes());
        System.out.println("Recettes déclarées : " + revenusGeneres().toPlainString() + " EUR");
        System.out.println("Destinations par nombre de passagers :");
        destinationsPopulaires().forEach((code, nombre) -> System.out.println(code + " : " + nombre));
    }
}
