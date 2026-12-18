package order;

import javax.swing.*;
import menu.MenuItem;

public class OrderItem {

private MenuItem menuItem;
private int quantity;




    public OrderItem(MenuItem menuItem, int quantity){
    this.menuItem = menuItem;
    this.quantity = quantity;
}

    public MenuItem getMenuItem() {
        return menuItem;
    }


    public int getQuantity() {
        return quantity;

    }

    public void setQuantity(int quantity) {

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        this.quantity = quantity;
    }

    public double calculateSubtotal() {
        return menuItem.getPrice() * quantity;
    }

    @Override
    public String toString() {
        return menuItem.getName() + " x " + quantity
                + " = " + calculateSubtotal() + " TL";
    }
}
