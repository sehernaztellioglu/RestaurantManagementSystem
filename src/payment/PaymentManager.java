
package payment;

import order.Order;
import order.OrderStatus;
import order.OrderItem;
import java.util.ArrayList;
import java.util.List;

public class PaymentManager {

    private final ArrayList<Integer> paidOrders = new ArrayList<>();

    public Payment processPayment(Payment payment) {



        if (payment == null) {
            throw new IllegalArgumentException(
                    "Payment cannot be null!"
            );
        }

        if (!payment.processPayment()) {
            throw new IllegalStateException("Payment failed!");
        }

        return payment;
    }

    public boolean validatePayment(double amount) {

        if (amount <= 0) {
            return false;
        }

        return true;
    }

    public double calculateChange(double received, double total) {

        if (received < total) {
            throw new IllegalArgumentException(
                    "Insufficient payment!"
            );
        }

        return received - total;
    }

    public Bill createBill(int billId, Order order, Payment payment) {

        List<BillItem> items = new ArrayList<>();

        for (OrderItem item : order.getItems()) {
            items.add(new BillItem(
                    item.getMenuItem().getName(),
                    item.getQuantity(),
                    item.getMenuItem().getPrice()
            ));
        }

        return new Bill(billId, order.getOrderId(), payment, items);
    }


    public Payment processPayment(Order order, Payment payment) {

        if (paidOrders.contains(order.getOrderId())) {
            throw new IllegalStateException("Order is already paid!");
        }

        if (order.getStatus() != OrderStatus.SERVED) {
            throw new IllegalStateException("Order is not served yet!");
        }

        if (Math.abs(payment.getAmount() - order.calculateTotal()) > 0.001) {
            throw new IllegalArgumentException("Incorrect payment amount!");
        }

        Payment result = processPayment(payment);
        paidOrders.add(order.getOrderId());
        return result;
    }
}
