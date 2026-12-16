package menu;

import exceptions.MenuItemNotFoundException;
import java.util.List;
import java.util.Scanner;

public class MenuManager {

    private final Menu menu;
    private final Scanner scanner;

    public MenuManager(Menu menu) {
        this(menu, new Scanner(System.in));
    }

    public MenuManager(Menu menu, Scanner scanner) {
        if (menu == null) {
            throw new IllegalArgumentException("Menu can not be null.");
        }
        this.menu = menu;
        this.scanner = scanner;
    }

    public Menu getMenu() {
        return menu;
    }

    //When the program opens, it adds ready-made items to the menu. (Default menu)
    public void loadDefaultMenu() {

        // Main Courses
        MainCourse meatball = new MainCourse("Grilled Meatballs", "200g beef meatballs, rice", 220.0, false);
        meatball.addIngredient("ground beef", 200);
        meatball.addIngredient("rice", 150);

        MainCourse bolognese = new MainCourse("Pasta Bolognese", "Pasta with spicy tomato sauce", 180.0, true, 2);
        bolognese.addIngredient("pasta", 120);
        bolognese.addIngredient("tomato sauce", 150);

        MainCourse mushroom = new MainCourse("Mushroom Risotto", "Creamy mushroom rice dish", 195.0, true);
        mushroom.addIngredient("rice", 120);
        mushroom.addIngredient("mushroom", 100);

        // Drinks
        Drink coke = new Drink("Coke", "330 ml", 60.0, Packaging.CAN, Temperature.COLD);
        Drink tea = new Drink("Tea", "Strong tea", 25.0, Packaging.GLASS, Temperature.WARM);
        Drink water = new Drink("Water", "Natural spring water", 15.0, Packaging.BOTTLE, Temperature.COLD);
        Drink fruitJuice = new Drink("Fruit Juice (Can)", "Mixed fruit juice", 45.0,
                Packaging.CAN, Temperature.COLD);

        // Desserts
        Dessert sufle = new Dessert("Sufle", "Hot chocolate sufle", 120.0, ServingTemperature.WARM);
        sufle.addIngredient("chocolate", 80);
        sufle.addIngredient("flour", 30);

        Dessert sutlac = new Dessert("Sütlaç", "Baked sütlaç", 90.0, ServingTemperature.COLD);
        sutlac.addIngredient("milk", 250);
        sutlac.addIngredient("rice", 40);

        menu.addItem(meatball);
        menu.addItem(bolognese);
        menu.addItem(mushroom);
        menu.addItem(coke);
        menu.addItem(tea);
        menu.addItem(water);
        menu.addItem(fruitJuice);
        menu.addItem(sufle);
        menu.addItem(sutlac);
    }

    //Displays the main menu until the user selects the exit option.(Console menu)
    public void run() {
        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readInt("Your Choice: ");
            switch (choice) {
                case 1:
                    System.out.println(menu);
                    break;
                case 2:
                    listByCategory();
                    break;
                case 3:
                    addItemInteractive();
                    break;
                case 4:
                    removeItemInteractive();
                    break;
                case 5:
                    searchItemInteractive();
                    break;
                case 6:
                    updatePriceInteractive();
                    break;
                case 7:
                    toggleAvailabilityInteractive();
                    break;
                case 0:
                    running = false;
                    System.out.println("Exiting from the menu management.");
                    break;
                default:
                    System.out.println("Invalid selection, please try again.");
            }
        }
    }

    private void printMainMenu() {
        System.out.println();
        System.out.println("===== MENU MANAGEMENT =====");
        System.out.println("1 - List entire menu");
        System.out.println("2 - List by category");
        System.out.println("3 - Add product");
        System.out.println("4 - Delete product");
        System.out.println("5 - Search for products");
        System.out.println("6 - Update price");
        System.out.println("7 - Make the product sold out / available");
        System.out.println("0 - Exit");
    }

    private void listByCategory() {
        System.out.println("1 - Main Courses");
        System.out.println("2 - Drinks");
        System.out.println("3 - Desserts");
        int choice = readInt("Category: ");
        List<? extends MenuItem> list;
        switch (choice) {
            case 1:
                list = menu.getMainCourses();
                break;
            case 2:
                list = menu.getDrinks();
                break;
            case 3:
                list = menu.getDesserts();
                break;
            default:
                System.out.println("Invalid category.");
                return;
        }
        if (list.isEmpty()) {
            System.out.println("There are no products in this category.");
        } else {
            for (MenuItem item : list) {
                System.out.println(item);
            }
        }
    }

    private void addItemInteractive() {
        System.out.println("Product type to be added: 1 - Main Course, 2 - Drink, 3 - Dessert");
        int type = readInt("Type: ");
        if (type < 1 || type > 3) {
            System.out.println("Invalid type.");
            return;
        }

        String name = readLine("Product name: ");
        String description = readLine("Description: ");
        double price = readDouble("Price (TL): ");

        try {
            MenuItem item;
            switch (type) {
                case 1:
                    boolean vegetarian = readYesNo("Vegetarian? (y/n): ");
                    int spice = readInt("Spice level (0-3): ");
                    item = new MainCourse(name, description, price, vegetarian, spice);
                    break;
                case 2:
                    item = new Drink(name, description, price, readPackaging(), readDrinkTemperature());
                    break;
                default:
                    item = new Dessert(name, description, price, readServingTemperature());
                    break;
            }
            if (menu.addItem(item)) {
                System.out.println("Added product: " + item);
            } else {
                System.out.println("A product with this name already exists; it was not added..");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void removeItemInteractive() {
        String name = readLine("Name of the product to be deleted: ");
        try {
            MenuItem removed = menu.removeItem(name);
            System.out.println("Deleted: " + removed.getName());
        } catch (MenuItemNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private void searchItemInteractive() {
        String name = readLine("Name of the product to be searched for: ");
        try {
            System.out.println(menu.findItem(name));
        } catch (MenuItemNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private void updatePriceInteractive() {
        String name = readLine("Name of the product whose price will change: ");
        try {
            MenuItem item = menu.findItem(name);
            double newPrice = readDouble("New price (TL): ");
            item.setPrice(newPrice);
            System.out.println("Updated: " + item);
        } catch (MenuItemNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void toggleAvailabilityInteractive() {
        String name = readLine("Product name: ");
        try {
            MenuItem item = menu.findItem(name);
            item.setAvailable(!item.isAvailable());
            System.out.println("Updated: " + item);
        } catch (MenuItemNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    // Selection helpers (enum reading)
    private Packaging readPackaging() {
        while (true) {
            int c = readInt("Service type (1 - Glass, 2 - Can, 3 - Bottle): ");
            if (c == 1) return Packaging.GLASS;
            if (c == 2) return Packaging.CAN;
            if (c == 3) return Packaging.BOTTLE;
            System.out.println("Invalid choice.");
        }
    }
    private Temperature readDrinkTemperature() {
        while (true) {
            int c = readInt("Temperature (1 - Warm, 2 - Cold): ");
            if (c == 1) return Temperature.WARM;
            if (c == 2) return Temperature.COLD;
            System.out.println("Invalid choice.");
        }
    }
    private ServingTemperature readServingTemperature() {
        while (true) {
            int c = readInt("Service temperature (1 - Warm, 2 - Cold): ");
            if (c == 1) return ServingTemperature.WARM;
            if (c == 2) return ServingTemperature.COLD;
            System.out.println("Invalid choice.");
        }
    }

    // Safe input reading
    private String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
    private int readInt(String prompt) {
        while (true) {
            String text = readLine(prompt);
            try {
                return Integer.parseInt(text);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }
    private double readDouble(String prompt) {
        while (true) {
            String text = readLine(prompt).replace(',', '.');
            try {
                return Double.parseDouble(text);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
    private boolean readYesNo(String prompt) {
        while (true) {
            String text = readLine(prompt).toLowerCase();
            if (text.equals("y") || text.equals("yes")) return true;
            if (text.equals("n") || text.equals("no")) return false;
            System.out.println("Please enter y or n.");
        }
    }
}