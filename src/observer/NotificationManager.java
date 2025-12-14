package observer;

import java.util.ArrayList;
import java.util.List;

/**
 * Subject du pattern Observer
 * Gère les observateurs et les notifie
 */
public class NotificationManager {
    private List<NotificationObserver> observers;

    public NotificationManager() {
        this.observers = new ArrayList<>();
    }

    public void addObserver(NotificationObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(NotificationObserver observer) {
        observers.remove(observer);
    }

    public void notifyObservers(String message) {
        for (NotificationObserver observer : observers) {
            observer.update(message);
        }
    }
}
