package kitchen;
import order.Order;
import order.OrderManager;
import order.OrderStatus;

public class Kitchen {
    private OrderManager orderManager;

    public Kitchen(OrderManager orderManager) {
        this.orderManager = orderManager;
    }

    public void displayPendingOrders() {
        for (Order order : orderManager.getOrders()) {
            if (order.getStatus() == OrderStatus.PENDING) {
                System.out.println(order);
            }
        }
    }

    public void startPreparing(int orderId) {
        Order order = orderManager.findOrder(orderId);

        if (order == null) {
            throw new IllegalArgumentException("Order not found");
        }

        if (order.getStatus() != OrderStatus.PENDING) {
            throw new IllegalStateException("Order is not pending");
        }

        order.setStatus(OrderStatus.PREPARING);
    }

    public void markAsReady(int orderId) {
        Order order = orderManager.findOrder(orderId);

        if (order == null) {
            throw new IllegalArgumentException("Order not found");
        }

        if (order.getStatus() != OrderStatus.PREPARING) {
            throw new IllegalStateException("Order is not preparing");
        }

        order.setStatus(OrderStatus.READY);
    }

    public void markAsServed(int orderId) {
        Order order = orderManager.findOrder(orderId);

        if (order == null) {
            throw new IllegalArgumentException("Order not found");
        }

        if (order.getStatus() != OrderStatus.READY) {
            throw new IllegalStateException("Order is not ready");
        }

        order.setStatus(OrderStatus.SERVED);
    }

}
