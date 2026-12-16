package inventory;

public class Ingredient implements Stockable {

    private final String name;
    private final Unit unit;
    private double quantity;
    private double lowStockThreshold; // When the value drops below this level, a "low stock" warning is issued.

    public Ingredient(String name, Unit unit, double quantity, double lowStockThreshold) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Material name cannot be empty.");
        }
        if (unit == null) {
            throw new IllegalArgumentException("The unit of measurement cannot be empty.");
        }
        if (quantity < 0 || lowStockThreshold < 0) {
            throw new IllegalArgumentException("The quantity and the threshold value cannot be negative.");
        }
        this.name = name.trim().toLowerCase();
        this.unit = unit;
        this.quantity = quantity;
        this.lowStockThreshold = lowStockThreshold;
    }

    public Ingredient(String name, Unit unit, double quantity) {
        this(name, unit, quantity, 0);
    }

    // ---------- Inventory operations ----------
    public boolean hasEnough(double amount) {
        return quantity >= amount;
    }

    public void increase(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("The amount to be added must be positive.");
        }
        quantity += amount;
    }

    public void decrease(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("The amount to be deducted must be positive.");
        }
        if (!hasEnough(amount)) {
            throw new IllegalArgumentException("Insufficient stock: " + name);
        }
        quantity -= amount;
    }

    public boolean isLowStock() {
        return quantity <= lowStockThreshold;
    }

    // ---------- Getter / Setter ----------
    public String getName() {
        return name;
    }

    public Unit getUnit() {
        return unit;
    }

    public double getQuantity() {
        return quantity;
    }

    public double getLowStockThreshold() {
        return lowStockThreshold;
    }

    public void setLowStockThreshold(double lowStockThreshold) {
        if (lowStockThreshold < 0) {
            throw new IllegalArgumentException("The threshold value cannot be negative.");
        }
        this.lowStockThreshold = lowStockThreshold;
    }

    //Printing / Comparison
    @Override
    public String toString() {
        return String.format("%s: %.1f %s%s", name, quantity, unit,
                isLowStock() ? " (Low stock!)" : "");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Ingredient)) return false;
        return name.equals(((Ingredient) o).name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }
}