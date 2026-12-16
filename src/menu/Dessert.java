package menu;

public class Dessert extends MenuItem {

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