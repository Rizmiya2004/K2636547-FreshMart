import java.util.*;
import java.util.stream.Collectors;

/** Product catalogue. A LinkedHashMap gives fast lookup by ID and keeps insertion order. */
public class K2636547Inventory {
    private final Map<String, K2636547Product> products = new LinkedHashMap<>();
    private final Set<String> usedIds = new HashSet<>();

    public void add(K2636547Product product) {
        if (!usedIds.add(product.getId())) {
            throw new IllegalArgumentException("Product ID " + product.getId() + " has already been used.");
        }
        products.put(product.getId(), product);
    }

    public void remove(String id) {
        products.remove(get(id).getId());
    }

    public Optional<K2636547Product> findById(String id) {
        return Optional.ofNullable(products.get(id.trim().toUpperCase()));
    }

    public K2636547Product get(String id) {
        return findById(id).orElseThrow(() -> new IllegalArgumentException("No product with ID " + id + "."));
    }

    /** Linear search, case-insensitive, on part of the name or the exact ID. */
    public List<K2636547Product> search(String term) {
        String key = term.trim().toLowerCase();
        if (key.isEmpty()) {
            return List.of();
        }
        return products.values().stream()
                .filter(p -> p.getId().equalsIgnoreCase(key) || p.getName().toLowerCase().contains(key))
                .collect(Collectors.toList());
    }

    public List<K2636547Product> byCategory(K2636547Category category) {
        return products.values().stream()
                .filter(p -> p.getCategory() == category)
                .collect(Collectors.toList());
    }
}
