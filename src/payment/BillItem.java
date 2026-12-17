package payment;

public class BillItem {

    private String itemName;
    private int quantity;
    private double unitPrice;

    public BillItem(String itemName, int quantity, double unitPrice) {

        if (itemName == null || itemName.isBlank()
                || quantity <= 0 || unitPrice < 0) {
            throw new IllegalArgumentException("Invalid bill item!");
        }

        this.itemName = itemName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public String getItemName() {
        return itemName;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotalPrice() {
        return quantity * unitPrice;
    }
}