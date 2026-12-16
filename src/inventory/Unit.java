package inventory;

public enum Unit {
    GRAM("gr"),
    ML("ml"),
    AMOUNT("amount");

    private final String label;

    Unit(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}

