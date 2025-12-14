package observer;

/**
 * Observateur pour les notifications Email
 */
public class EmailNotification implements NotificationObserver {
    private String email;

    public EmailNotification(String email) {
        this.email = email;
    }

    @Override
    public void update(String message) {
        System.out.println("[EMAIL] Envoi à " + email + ": " + message);
    }
}
