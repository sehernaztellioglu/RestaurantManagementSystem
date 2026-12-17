package exceptions;

public class InsufficientStockException extends Exception {

    private final String ingredientName;
    private final double required;
    private final double available;

    public InsufficientStockException(String ingredientName, double required, double available) {
        super(String.format("Insufficient stock: %s (required: %.1f, available: %.1f, short by: %.1f)",
                ingredientName, required, available, required - available));
        this.ingredientName = ingredientName;
        this.required = required;
        this.available = available;
    }
    public String getIngredientName() {
        return ingredientName;
    }

    //Required amount
    public double getRequired() {
        return required;
    }

    // Available amount in the stock
    public double getAvailable() {
        return available;
    }

    public double getMissing() {
        return required - available;
    }
}