package inventory;

public interface Stockable {

    boolean hasEnough(double amount);
    void increase(double amount);
    void decrease(double amount);
    boolean isLowStock();
}