
package payment;

public class PaymentManager {

    public Payment processPayment(Payment payment) {

        if (payment == null) {
            throw new IllegalArgumentException(
                    "Payment cannot be null!"
            );
        }

        payment.processPayment();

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
}
