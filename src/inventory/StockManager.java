package inventory;
import inventory.StockManager;

import exceptions.InsufficientStockException;
import exceptions.MenuItemNotFoundException;
import menu.Menu;
import menu.MenuItem;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;


public class StockManager {

    private final Inventory inventory;
    private final Menu menu;
    private final Scanner scanner;


    public StockManager(Inventory inventory, Menu menu) {
        this(inventory, menu, new Scanner(System.in));
    }

    public StockManager(Inventory inventory, Menu menu, Scanner scanner) {
        if (inventory == null || menu == null) {
            throw new IllegalArgumentException("Inventory and menu cannot be null.");
        }
        this.inventory = inventory;
        this.menu = menu;
        this.scanner = scanner;
    }

    public Inventory getInventory() {
        return inventory;
    }

    //Loads the initial inventory consistent with the recipes in MenuManager.loadDefaultMenu().
    public void loadDefaultStock() {
        inventory.addIngredient(new Ingredient("ground beef", Unit.GRAM, 3000, 600));
        inventory.addIngredient(new Ingredient("pilav", Unit.GRAM, 4000, 800));
        inventory.addIngredient(new Ingredient("pasta", Unit.GRAM, 3000, 600));
        inventory.addIngredient(new Ingredient("tomato sauce", Unit.GRAM, 3000, 600));
        inventory.addIngredient(new Ingredient("rice", Unit.GRAM, 3000, 600));
        inventory.addIngredient(new Ingredient("mushroom", Unit.GRAM, 2000, 400));
        inventory.addIngredient(new Ingredient("chocolate", Unit.GRAM, 1500, 300));
        inventory.addIngredient(new Ingredient("flour", Unit.GRAM, 2000, 400));
        inventory.addIngredient(new Ingredient("milk", Unit.ML, 8000, 1500));
    }

    // Stock control and drop
    public void checkStock(MenuItem item, int portions) throws InsufficientStockException {
        validate(item, portions);
        for (Map.Entry<String, Double> entry : item.getRecipe().entrySet()) {
            double required = entry.getValue() * portions;
            double available = inventory.getIngredient(entry.getKey())
                    .map(Ingredient::getQuantity)
                    .orElse(0.0);
            if (available < required) {
                throw new InsufficientStockException(entry.getKey(), required, available);
            }
        }
    }

    public boolean canPrepare(MenuItem item, int portions) {
        try {
            checkStock(item, portions);
            return true;
        } catch (InsufficientStockException e) {
            return false;
        }
    }

    public void consumeIngredients(MenuItem item, int portions) throws InsufficientStockException {
        checkStock(item, portions);
        for (Map.Entry<String, Double> entry : item.getRecipe().entrySet()) {
            Optional<Ingredient> ingredient = inventory.getIngredient(entry.getKey());
            ingredient.ifPresent(i -> i.decrease(entry.getValue() * portions));
        }
    }
    public void syncMenuAvailability() {
        for (MenuItem item : menu.getItems()) {
            item.setAvailable(canPrepare(item, 1));
        }
    }

    private void validate(MenuItem item, int portions) {
        if (item == null) {
            throw new IllegalArgumentException("The product cannot be null.");
        }
        if (portions < 1) {
            throw new IllegalArgumentException("The number of portions must be at least 1.");
        }
    }

    //Console menu
    public void run() {
        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readInt("Your choice: ");
            switch (choice) {
                case 1:
                    System.out.println(inventory);
                    break;
                case 2:
                    addIngredientInteractive();
                    break;
                case 3:
                    restockInteractive();
                    break;
                case 4:
                    removeIngredientInteractive();
                    break;
                case 5:
                    showLowStock();
                    break;
                case 6:
                    prepareItemInteractive();
                    break;
                case 7:
                    checkItemInteractive();
                    break;
                case 0:
                    running = false;
                    System.out.println("Exiting inventory management.");
                    break;
                default:
                    System.out.println("Invalid selection, please try again.");
            }
        }
    }
    private void printMainMenu() {
        System.out.println();
        System.out.println("===== STOCK MANAGEMENT =====");
        System.out.println("1 - List the stock");
        System.out.println("2 - Add material");
        System.out.println("3 - Renew the stock");
        System.out.println("4 - Delete material");
        System.out.println("5 - Show items running low");
        System.out.println("6 - Prepare product (deduct from stock)");
        System.out.println("7 - Check if the product can be prepared");
        System.out.println("0 - Exit");
    }

    private void addIngredientInteractive() {
        String name = readLine("Ingredient name: ");
        Unit unit = readUnit();
        double quantity = readDouble("Starting amount: ");
        double threshold = readDouble("Decrease warning threshold: ");
        try {
            Ingredient ingredient = new Ingredient(name, unit, quantity, threshold);
            if (inventory.addIngredient(ingredient)) {
                System.out.println("Added: " + ingredient);
            } else {
                System.out.println("This item already exists; it was not added. Use 'Renew the stock' to add stock.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void restockInteractive() {
        String name = readLine("Ingredient name: ");
        double amount = readDouble("Amount to be added: ");
        try {
            if (inventory.restock(name, amount)) {
                System.out.println("Updated: " + inventory.getIngredient(name).get());
            } else {
                System.out.println("There is no such item in the inventory: " + name);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void removeIngredientInteractive() {
        String name = readLine("Name of the ingredient to be deleted: ");
        if (inventory.removeIngredient(name)) {
            System.out.println("Deleted: " + name);
        } else {
            System.out.println("There is no such item in the inventory: " + name);
        }
    }

    private void showLowStock() {
        List<Ingredient> low = inventory.getLowStockIngredients();
        if (low.isEmpty()) {
            System.out.println("There is no decreasing ingredients.");
        } else {
            System.out.println("Decreasing ingredients:");
            for (Ingredient ingredient : low) {
                System.out.println("  " + ingredient);
            }
        }
    }

    private void prepareItemInteractive() {
        String name = readLine("Name of the product to be prepared: ");
        int portions = readInt("Number of the portion: ");
        try {
            MenuItem item = menu.findItem(name);
            consumeIngredients(item, portions);
            System.out.println(portions + " portion of " + item.getName() + " prepared; ingredients deducted from stock.");
            showLowStock();
        } catch (MenuItemNotFoundException | InsufficientStockException e) {
            System.out.println(e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void checkItemInteractive() {
        String name = readLine("Product name: ");
        int portions = readInt("Portion number: ");
        try {
            MenuItem item = menu.findItem(name);
            checkStock(item, portions);
            System.out.println("Sufficient stock available for " + portions + " portion " + item.getName() + ".");
        } catch (MenuItemNotFoundException | InsufficientStockException e) {
            System.out.println(e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    private Unit readUnit() {
        while (true) {
            int c = readInt("Unit (1 - gram, 2 - ml, 3 - amount): ");
            if (c == 1) return Unit.GRAM;
            if (c == 2) return Unit.ML;
            if (c == 3) return Unit.AMOUNT;
            System.out.println("Invalid selection.");
        }
    }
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
                System.out.println("Please enter a valid number.");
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
}