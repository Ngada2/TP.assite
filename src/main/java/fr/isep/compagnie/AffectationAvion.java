package fr.isep.compagnie;

import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.BiPredicate;

public class AffectationAvion {
    public static <A, V> boolean affecterVol(V vol, List<A> avions,
            BiPredicate<A, V> disponible, BiConsumer<V, A> affectation) {
        if (vol == null || avions == null || disponible == null || affectation == null) {
            return false;
        }
        for (A avion : avions) {
            if (avion != null && disponible.test(avion, vol)) {
                affectation.accept(vol, avion);
                return true;
            }
        }
        return false;
    }
}
