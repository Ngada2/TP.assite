package fr.isep.compagnie;

import java.util.Objects;
import java.util.function.Consumer;

public class GestionVols<T> {
    private final StockageCrud<T> vols;
    private final Consumer<T> annulation;

    public GestionVols(StockageCrud<T> vols, Consumer<T> annulation) {
        this.vols = Objects.requireNonNull(vols);
        this.annulation = Objects.requireNonNull(annulation);
    }

    public T obtenirVol(String numeroVol) {
        return vols.chercher(numeroVol);
    }

    public boolean annulerVol(String numeroVol) {
        T vol = obtenirVol(numeroVol);
        if (vol == null) {
            return false;
        }
        annulation.accept(vol);
        return true;
    }
}
