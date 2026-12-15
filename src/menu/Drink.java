package menu;


public class Drink extends MenuItem {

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

    private Packaging packaging;
    private Temperature temperature;

    public Drink(String name, String description, double price,
                 Packaging packaging, Temperature temperature) {
        super(name, description, price);
        setPackaging(packaging);
        setTemperature(temperature);
    }

    @Override
    public String getCategory() {
        return "Drink";
    }

    public Packaging getPackaging() {
        return packaging;
    }

    public void setPackaging(Packaging packaging) {
        if (packaging == null) {
            throw new IllegalArgumentException("Service type cannot be empty.");
        }
        this.packaging = packaging;
    }

    public Temperature getTemperature() {
        return temperature;
    }

    public void setTemperature(Temperature temperature) {
        if (temperature == null) {
            throw new IllegalArgumentException("Temperature information cannot be empty.");
        }
        this.temperature = temperature;
    }

    public boolean isCold() {
        return temperature == Temperature.COLD;
    }

    @Override
    public String toString() {
        return super.toString() + " | " + packaging + ", " + temperature;
    }
}