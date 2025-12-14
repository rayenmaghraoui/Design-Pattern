package observer;

/**
 * Observateur pour les notifications In-App
 */
public class InAppNotification implements NotificationObserver {
    private String userId;

    public InAppNotification(String userId) {
        this.userId = userId;
    }

    @Override
    public void update(String message) {
        System.out.println("[IN-APP] Notification pour l'utilisateur " + userId + ": " + message);
    }
}
