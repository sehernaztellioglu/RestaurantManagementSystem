package order;

import java.util.ArrayList;

public class OrderManager {
    private ArrayList<Order> orders;
    private int nextOrderId;

    public OrderManager() {
        this.orders = new ArrayList<>();
        this.nextOrderId = 1;
    }
    public Order createOrder(int tableId) {
        Order order = new Order(nextOrderId, tableId);
        orders.add(order);
        nextOrderId++;
        return order;
    }
    public Order findOrder(int orderId) {
        for (Order order : orders) {
            if (order.getOrderId() == orderId) {
                return order;
            }
        }
        return null;
    }

    public void cancelOrder(int orderId) {
        Order order = findOrder(orderId);

        if (order == null) {
            throw new IllegalArgumentException("Order not found");
        }

        if (order.getStatus() == OrderStatus.SERVED) {
            throw new IllegalStateException("Served order cannot be cancelled");
        }

        order.setStatus(OrderStatus.CANCELLED);
    }

    public void displayOrders() {
        if (orders.isEmpty()) {
            System.out.println("No orders found.");
            return;
        }

        for (Order order : orders) {
            System.out.println(order);
            System.out.println("----------------");
        }
    }

    public ArrayList<Order> getOrders() {
        return new ArrayList<>(orders);
    }


}
