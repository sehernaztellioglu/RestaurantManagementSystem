package menu;

public class MainCourse extends MenuItem {

    public static final int MIN_SPICE_LEVEL = 0;
    public static final int MAX_SPICE_LEVEL = 3;

    private boolean vegetarian;
    private int spiceLevel; // 0 = no spice, 3 = so hot

    public MainCourse(String name, String description, double price,
                      boolean vegetarian, int spiceLevel) {
        super(name, description, price);
        this.vegetarian = vegetarian;
        setSpiceLevel(spiceLevel);
    }

    public MainCourse(String name, String description, double price, boolean vegetarian) {
        this(name, description, price, vegetarian, MIN_SPICE_LEVEL);
    }

    @Override
    public String getCategory() {
        return "Main Course";
    }

    public boolean isVegetarian() {
        return vegetarian;
    }

    public void setVegetarian(boolean vegetarian) {
        this.vegetarian = vegetarian;
    }

    public int getSpiceLevel() {
        return spiceLevel;
    }

    public void setSpiceLevel(int spiceLevel) {
        if (spiceLevel < MIN_SPICE_LEVEL || spiceLevel > MAX_SPICE_LEVEL) {
            throw new IllegalArgumentException(
                    "Spice level should be between " + MIN_SPICE_LEVEL + " and " + MAX_SPICE_LEVEL);
        }
        this.spiceLevel = spiceLevel;
    }

    @Override
    public String toString() {
        return super.toString()
                + (vegetarian ? " | Vegetarian" : "")
                + (spiceLevel > 0 ? " | Spice level: " + spiceLevel : "");
    }
}
