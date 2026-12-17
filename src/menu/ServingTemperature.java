package menu;

/** The serving temperature type of dessert.*/
public enum ServingTemperature {
    WARM("Warm service"),
    COLD("Cold service");

    private final String label;

    ServingTemperature(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}