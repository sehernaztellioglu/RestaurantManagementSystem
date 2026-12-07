package payment;

public class CashPayment extends Payment {

    private double receivedAmount;

    public CashPayment(double amount, double receivedAmount) {
        super(amount);
        this.receivedAmount = receivedAmount;
    }

    @Override
    public boolean processPayment() {

        if (receivedAmount < getAmount()) {
            System.out.println("Not enough cash!");
            return false;
        }

        System.out.println("Cash payment successful!");
        System.out.println("Change: " +
                (receivedAmount - getAmount()) + " TL");

        return true;
    }

    @Override
    public String getPaymentMethod() {
        return "Cash";
    }
}