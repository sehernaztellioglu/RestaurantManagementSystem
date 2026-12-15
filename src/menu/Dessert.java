package menu;


public class Dessert extends MenuItem {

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

    private ServingTemperature servingTemperature;

    public Dessert(String name, String description, double price,
                   ServingTemperature servingTemperature) {
        super(name, description, price);
        setServingTemperature(servingTemperature);
    }

    @Override
    public String getCategory() {
        return "Dessert";
    }

    public ServingTemperature getServingTemperature() {
        return servingTemperature;
    }

    public void setServingTemperature(ServingTemperature servingTemperature) {
        if (servingTemperature == null) {
            throw new IllegalArgumentException("Service temperature cannot be empty.");
        }
        this.servingTemperature = servingTemperature;
    }

    @Override
    public String toString() {
        return super.toString() + " | " + servingTemperature;
    }
}