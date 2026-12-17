
package payment;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Bill {

    private int billId;
    private int orderId;
    private Payment payment;
    private LocalDate date;
    private List<BillItem> items;

    public Bill(int billId, int orderId, Payment payment,
                List<BillItem> items) {

        if (payment == null || items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Invalid bill data!");
        }

        this.billId = billId;
        this.orderId = orderId;
        this.payment = payment;
        this.date = LocalDate.now();
        this.items = new ArrayList<>(items);
    }

    public int getBillId() {
        return billId;
    }

    public int getOrderId() {
        return orderId;
    }

    public Payment getPayment() {
        return payment;
    }

    public LocalDate getDate() {
        return date;
    }

    public List<BillItem> getItems() {
        return new ArrayList<>(items);
    }

    public void printBill() {

        System.out.println("\n========== RESTAURANT BILL ==========");
        System.out.println("Bill ID: " + billId);
        System.out.println("Order ID: " + orderId);
        System.out.println("Date: " + date);

        for (BillItem item : items) {
            System.out.println(
                    item.getItemName() +
                            " x " + item.getQuantity() +
                            " = " + item.getTotalPrice() + " TL"
            );
        }

        System.out.println("-------------------------------------");
        System.out.println("Payment Method: " +
                payment.getPaymentMethod());
        System.out.println("Total Amount: " +
                payment.getAmount() + " TL");
        System.out.println("=====================================");
    }
}

