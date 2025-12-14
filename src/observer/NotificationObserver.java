package observer;

/**
 * DESIGN PATTERN: Observer
 * Interface pour les observateurs de notifications
 * Principe SOLID: Dependency Inversion - dépend d'une abstraction
 */
public interface NotificationObserver {
    void update(String message);
}
