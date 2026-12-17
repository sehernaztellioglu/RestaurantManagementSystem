
package payment;

public class CardPayment extends Payment {

    private String cardHolder;
    private String lastFourDigits;

    public CardPayment(double amount, String cardHolder,
                       String lastFourDigits) {
        super(amount);
        this.cardHolder = cardHolder;
        this.lastFourDigits = lastFourDigits;
    }

    @Override
    public boolean processPayment() {

        if (cardHolder == null || cardHolder.isBlank()
                || lastFourDigits == null
                || !lastFourDigits.matches("\\d{4}")) {

            System.out.println("Invalid card information!");
            return false;
        }

        System.out.println("Card payment successful!");
        System.out.println("Card holder: " + cardHolder);
        System.out.println("Card ending: " + lastFourDigits);

        return true;
    }

    @Override
    public String getPaymentMethod() {
        return "Card";
    }
}

