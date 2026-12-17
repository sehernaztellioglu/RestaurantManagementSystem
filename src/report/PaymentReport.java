
package report;

public class PaymentReport extends Report {

    private double cashPayments;
    private double cardPayments;

    public PaymentReport(double cashPayments, double cardPayments) {
        super("Payment Report");

        if (cashPayments < 0 || cardPayments < 0) {
            throw new IllegalArgumentException(
                    "Payment amounts cannot be negative!"
            );
        }

        this.cashPayments = cashPayments;
        this.cardPayments = cardPayments;
    }

    @Override
    public void generateReport() {
        displayReportInfo();

        System.out.println("Cash Payments: " + cashPayments);
        System.out.println("Card Payments: " + cardPayments);

        System.out.println(
                "Total Payments: " + getTotalPayments()
        );
    }

    public double getTotalPayments() {
        return cashPayments + cardPayments;
    }
}

