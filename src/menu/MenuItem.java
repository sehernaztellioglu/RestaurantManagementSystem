package menu;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;


public abstract class MenuItem implements Orderable {

    private String name;
    private String description;
    private double price;
    private boolean available;
    private final Map<String, Double> recipe;

    protected MenuItem(String name, String description, double price) {
        setName(name);
        this.description = (description == null) ? "" : description;
        setPrice(price);
        this.available = true;
        this.recipe = new HashMap<>();
    }

    public abstract String getCategory();

    public void addIngredient(String ingredientName, double quantity) {
        if (ingredientName == null || ingredientName.isBlank()) {
            throw new IllegalArgumentException("Material name cannot be empty.");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Material quantity must be positive.");
        }
        recipe.put(ingredientName.trim().toLowerCase(), quantity);
    }

    public Map<String, Double> getRecipe() {
        return Collections.unmodifiableMap(recipe);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product name cannot be empty.");
        }
        this.name = name.trim();
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = (description == null) ? "" : description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }
        this.price = price;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s - %.2f TL%s", getCategory(), name, price,
                available ? "" : " (Out of stock)");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MenuItem)) return false;
        MenuItem other = (MenuItem) o;
        return name.equalsIgnoreCase(other.name);
    }

    @Override
    public int hashCode() {
        return name.toLowerCase().hashCode();
    }
}