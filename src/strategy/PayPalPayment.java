package strategy;

/**
 * Stratégie de paiement par PayPal
 */
public class PayPalPayment implements PaymentStrategy {
    private String email;

    public PayPalPayment(String email) {
        this.email = email;
    }

    @Override
    public boolean pay(double amount) {
        // Simulation du paiement
        System.out.println("Paiement de " + amount + " DT via PayPal");
        return true;
    }

    @Override
    public String getPaymentMethod() {
        return "PayPal";
    }
}
