package decorator;

import models.Service;

/**
 * DESIGN PATTERN: Decorator
 * Interface pour les services décorés
 */
public interface ServiceComponent {
    String getDescription();

    double getPrice();

    Service getService();
}
