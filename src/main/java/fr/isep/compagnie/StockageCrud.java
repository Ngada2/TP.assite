package fr.isep.compagnie;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Stockage CRUD en mémoire, indépendant des classes métier. */
public class StockageCrud<T> {
    private final Map<String, T> elements = new LinkedHashMap<>();

    public boolean ajouter(String id, T element) {
        if (id == null || id.trim().isEmpty() || element == null || elements.containsKey(id)) {
            return false;
        }
        elements.put(id, element);
        return true;
    }

    public T chercher(String id) {
        return elements.get(id);
    }

    public boolean modifier(String id, T element) {
        if (element == null || !elements.containsKey(id)) {
            return false;
        }
        elements.put(id, element);
        return true;
    }

    public boolean supprimer(String id) {
        return elements.remove(id) != null;
    }

    public List<T> lister() {
        return new ArrayList<>(elements.values());
    }
}
