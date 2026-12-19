package exceptions;


public class MenuItemNotFoundException extends Exception {

    private final String itemName;

    public MenuItemNotFoundException(String itemName) {
        super("No product with this " + itemName + " name could be found on the menu." );
        this.itemName = itemName;
    }

    public String getItemName() {
        return itemName;
    }
}