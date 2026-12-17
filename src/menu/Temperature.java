package menu;

/** the temperature type of serving the drinks. */
public enum Temperature {
    WARM("Warm"),
    COLD("Cold");

    private final String label;

    Temperature(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}