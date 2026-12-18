package kitchen;
import inventory.StockManager;
import order.Order;
import order.OrderManager;
import order.OrderStatus;
import inventory.StockManager;
import order.OrderItem;
import java.util.Map;
import java.util.HashMap;
import inventory.Ingredient;
import exceptions.InsufficientStockException;

public class Kitchen {
    private OrderManager orderManager;
    private StockManager stockManager;

    public Kitchen(OrderManager orderManager, StockManager stockManager) {
        this.orderManager = orderManager;
        this.stockManager = stockManager;
    }

    public void displayPendingOrders() {
        for (Order order : orderManager.getOrders()) {
            if (order.getStatus() == OrderStatus.PENDING) {
                System.out.println(order);
            }
        }
    }

    private Map<String, Double> calculateRequiredIngredients(Order order) {
        Map<String, Double> required = new HashMap<>();

        for (OrderItem item : order.getItems()) {
            for (Map.Entry<String, Double> entry :
                    item.getMenuItem().getRecipe().entrySet()) {

                double amount = entry.getValue() * item.getQuantity();

                required.merge(entry.getKey(), amount, Double::sum);
            }
        }

        return required;
    }

    public void startPreparing(int orderId)
            throws InsufficientStockException {
        Order order = orderManager.findOrder(orderId);

        if (order == null) {
            throw new IllegalArgumentException("Order not found");
        }

        if (order.getStatus() != OrderStatus.PENDING) {
            throw new IllegalStateException("Order is not pending");
        }
        checkOrderStock(order);

        for (OrderItem item : order.getItems()) {
            stockManager.consumeIngredients(
                    item.getMenuItem(), item.getQuantity());
        }

        stockManager.syncMenuAvailability();
        order.setStatus(OrderStatus.PREPARING);
    }

    private void checkOrderStock(Order order)
            throws InsufficientStockException {

        Map<String, Double> required = calculateRequiredIngredients(order);

        for (Map.Entry<String, Double> entry : required.entrySet()) {

            double available = stockManager.getInventory()
                    .getIngredient(entry.getKey())
                    .map(Ingredient::getQuantity)
                    .orElse(0.0);

            if (available < entry.getValue()) {
                throw new InsufficientStockException(
                        entry.getKey(), entry.getValue(), available);
            }
        }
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
