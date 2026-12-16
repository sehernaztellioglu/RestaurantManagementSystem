package menu;

/** the type of serving the drink */
public enum Packaging {
    GLASS("Glass"),
    CAN("Can"),
    BOTTLE("Bottle");

    private final String label;

    Packaging(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}