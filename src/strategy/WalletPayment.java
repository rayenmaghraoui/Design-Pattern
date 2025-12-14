package strategy;

import models.Client;

/* Stratégie de paiement par Wallet*/
public class WalletPayment implements PaymentStrategy {
    private Client client;

    public WalletPayment(Client client) {
        this.client = client;
    }

    @Override
    public boolean pay(double amount) {
        if (client.getWalletBalance() >= amount) {
            client.setWalletBalance(client.getWalletBalance() - amount);
            System.out.println("Paiement de " + amount + " DT via Wallet. Nouveau solde: " + client.getWalletBalance());
            return true;
        }
        System.out.println("Solde insuffisant dans le wallet");
        return false;
    }

    @Override
    public String getPaymentMethod() {
        return "Wallet";
    }
}
