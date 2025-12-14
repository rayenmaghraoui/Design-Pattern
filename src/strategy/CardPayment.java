package strategy;

/**
 * Stratégie de paiement par carte bancaire
 */
public class CardPayment implements PaymentStrategy {
    private String cardNumber;
    private String cvv;

    public CardPayment(String cardNumber, String cvv) {
        this.cardNumber = cardNumber;
        this.cvv = cvv;
    }

    @Override
    public boolean pay(double amount) {
        // Simulation du paiement
        System.out.println("Paiement de " + amount + " DT par carte bancaire");
        return true;
    }

    @Override
    public String getPaymentMethod() {
        return "Carte Bancaire";
    }
}
