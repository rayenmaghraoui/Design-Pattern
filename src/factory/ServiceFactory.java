package factory;

import models.Service;

/**
 * DESIGN PATTERN: Factory
 * Crée des services selon la catégorie
 */
public class ServiceFactory {

    public static Service createService(String id, String category, String providerId) {
        switch (category.toUpperCase()) {
            case "COIFFURE":
                return new Service(id, "Coupe de cheveux", "Coiffure", 30.0, 45, providerId);
            case "MENAGE":
                return new Service(id, "Ménage complet", "Ménage", 50.0, 120, providerId);
            case "MAINTENANCE":
                return new Service(id, "Réparation électrique", "Maintenance", 80.0, 60, providerId);
            case "COACHING":
                return new Service(id, "Séance de coaching", "Coaching", 100.0, 60, providerId);
            default:
                return new Service(id, "Service personnalisé", category, 40.0, 60, providerId);
        }
    }
}
