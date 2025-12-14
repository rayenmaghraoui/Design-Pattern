package observer;

/**
 * Observateur pour les notifications SMS
 */
public class SMSNotification implements NotificationObserver {
    private String phone;

    public SMSNotification(String phone) {
        this.phone = phone;
    }

    @Override
    public void update(String message) {
        System.out.println("[SMS] Envoi au " + phone + ": " + message);
    }
}
