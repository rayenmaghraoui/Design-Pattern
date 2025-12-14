import gui.LoginFrame;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            LoginFrame loginFrame = new LoginFrame();
            loginFrame.setVisible(true);
        });

        System.out.println("=================================================");
        System.out.println("     SMARTBOOKING PLATFORM - Version 1.0");
        System.out.println("=================================================");
        System.out.println("\nDESIGN PATTERNS IMPLÉMENTÉS:");
        System.out.println("1. Singleton - Gestion centralisée des managers");
        System.out.println("2. Factory - Création d'utilisateurs et services");
        System.out.println("3. Strategy - Différentes méthodes de paiement");
        System.out.println("4. Observer - Système de notifications");
        System.out.println("5. Decorator - Enrichissement des services");
        System.out.println("\nPRINCIPES SOLID APPLIQUÉS:");
        System.out.println("✓ Single Responsibility Principle");
        System.out.println("✓ Open/Closed Principle");
        System.out.println("✓ Liskov Substitution Principle");
        System.out.println("✓ Interface Segregation Principle");
        System.out.println("✓ Dependency Inversion Principle");
        System.out.println("\nFONCTIONNALITÉS:");
        System.out.println("• Gestion des utilisateurs (Client, Prestataire, Admin)");
        System.out.println("• Catalogue de services et catégories");
        System.out.println("• Système de réservation complet");
        System.out.println("• Paiement multi-méthodes");
        System.out.println("• Notifications multi-canaux");
        System.out.println("• Recherche et filtres");
        System.out.println("• Historique des réservations");
        System.out.println("=================================================\n");
    }
}
