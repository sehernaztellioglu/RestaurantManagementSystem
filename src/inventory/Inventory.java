package inventory;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;


public class Inventory {

    private final Map<String, Ingredient> ingredients = new LinkedHashMap<>();

    // ---------- Add / Delete ----------
    public boolean addIngredient(Ingredient ingredient) {
        if (ingredient == null) {
            throw new IllegalArgumentException("The item to be added cannot be null.");
        }
        if (ingredients.containsKey(ingredient.getName())) {
            return false;
        }
        ingredients.put(ingredient.getName(), ingredient);
        return true;
    }

    public boolean removeIngredient(String name) {
        return ingredients.remove(normalize(name)) != null;
    }

    // ---------- Search ----------
    public Optional<Ingredient> getIngredient(String name) {
        return Optional.ofNullable(ingredients.get(normalize(name)));
    }

    public boolean contains(String name) {
        return ingredients.containsKey(normalize(name));
    }

    // ---------- Inventory operations ----------
    public boolean restock(String name, double amount) {
        Optional<Ingredient> found = getIngredient(name);
        if (found.isEmpty()) {
            return false;
        }
        found.get().increase(amount);
        return true;
    }
    public List<Ingredient> getLowStockIngredients() {
        List<Ingredient> result = new ArrayList<>();
        for (Ingredient ingredient : ingredients.values()) {
            if (ingredient.isLowStock()) {
                result.add(ingredient);
            }
        }
        return result;
    }

    //Getter (It presents all the materials as an immutable collection)
    public Collection<Ingredient> getAllIngredients() {
        return Collections.unmodifiableCollection(ingredients.values());
    }

    public int size() {
        return ingredients.size();
    }

    public boolean isEmpty() {
        return ingredients.isEmpty();
    }

    // Helper
    private String normalize(String name) {
        return name == null ? "" : name.trim().toLowerCase();
    }

    //Printing
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("=== INVENTORY ===\n");
        if (ingredients.isEmpty()) {
            sb.append("(Inventory is empty)\n");
        } else {
            for (Ingredient ingredient : ingredients.values()) {
                sb.append(ingredient).append("\n");
            }
        }
        return sb.toString();
    }
}