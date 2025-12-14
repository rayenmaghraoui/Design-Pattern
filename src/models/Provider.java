package models;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe Prestataire
 */
public class Provider extends User {
    private List<Service> services;
    private List<String> availableSlots;
    private double rating;

    public Provider(String id, String name, String email, String phone, String password) {
        super(id, name, email, phone, password);
        this.services = new ArrayList<>();
        this.availableSlots = new ArrayList<>();
        this.rating = 4.5;
        initializeSlots();
    }

    private void initializeSlots() {
        availableSlots.add("09:00");
        availableSlots.add("10:00");
        availableSlots.add("11:00");
        availableSlots.add("14:00");
        availableSlots.add("15:00");
        availableSlots.add("16:00");
    }

    @Override
    public String getUserType() {
        return "PROVIDER";
    }

    public List<Service> getServices() {
        return services;
    }

    public void addService(Service service) {
        services.add(service);
    }

    public List<String> getAvailableSlots() {
        return availableSlots;
    }

    public double getRating() {
        return rating;
    }
}
