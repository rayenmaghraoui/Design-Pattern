package services;

import models.*;
import java.util.*;

/**
 * DESIGN PATTERN: Singleton
 * Gestionnaire centralisé des services
 */
public class ServiceManager {
    private static ServiceManager instance;
    private Map<String, Service> services;
    private int serviceCounter = 1;

    private ServiceManager() {
        this.services = new HashMap<>();
        initializeDefaultServices();
    }

    public static ServiceManager getInstance() {
        if (instance == null) {
            instance = new ServiceManager();
        }
        return instance;
    }

    private void initializeDefaultServices() {
        // Services par défaut pour les prestataires
        Service s1 = new Service("S001", "Coupe Homme", "Coiffure", 25.0, 30, "P001");
        Service s2 = new Service("S002", "Coupe Femme", "Coiffure", 35.0, 45, "P001");
        Service s3 = new Service("S003", "Coloration", "Coiffure", 80.0, 120, "P001");
        Service s4 = new Service("S004", "Ménage Appartement", "Ménage", 50.0, 120, "P002");
        Service s5 = new Service("S005", "Ménage Maison", "Ménage", 80.0, 180, "P002");

        services.put(s1.getId(), s1);
        services.put(s2.getId(), s2);
        services.put(s3.getId(), s3);
        services.put(s4.getId(), s4);
        services.put(s5.getId(), s5);

        // Ajouter les services aux prestataires
        Provider p1 = (Provider) UserManager.getInstance().getUser("P001");
        Provider p2 = (Provider) UserManager.getInstance().getUser("P002");

        if (p1 != null) {
            p1.addService(s1);
            p1.addService(s2);
            p1.addService(s3);
        }

        if (p2 != null) {
            p2.addService(s4);
            p2.addService(s5);
        }

        serviceCounter = 6;
    }

    public void addService(Service service) {
        services.put(service.getId(), service);
    }

    public Service getService(String id) {
        return services.get(id);
    }

    public List<Service> getAllServices() {
        return new ArrayList<>(services.values());
    }

    public List<Service> getServicesByCategory(String category) {
        List<Service> result = new ArrayList<>();
        for (Service service : services.values()) {
            if (service.getCategory().equalsIgnoreCase(category)) {
                result.add(service);
            }
        }
        return result;
    }

    public List<Service> getServicesByProvider(String providerId) {
        List<Service> result = new ArrayList<>();
        for (Service service : services.values()) {
            if (service.getProviderId().equals(providerId)) {
                result.add(service);
            }
        }
        return result;
    }

    public List<Service> searchServices(String keyword) {
        List<Service> result = new ArrayList<>();
        String lowerKeyword = keyword.toLowerCase();
        for (Service service : services.values()) {
            if (service.getName().toLowerCase().contains(lowerKeyword) ||
                    service.getCategory().toLowerCase().contains(lowerKeyword)) {
                result.add(service);
            }
        }
        return result;
    }

    public String generateServiceId() {
        return "S" + String.format("%03d", serviceCounter++);
    }
}
