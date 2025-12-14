package strategy;

/**
 * DESIGN PATTERN: Strategy
 * Interface pour les stratégies de paiement
 * Principe SOLID: Interface Segregation - interface spécifique au paiement
 */
public interface PaymentStrategy {
    boolean pay(double amount);

    String getPaymentMethod();
}
