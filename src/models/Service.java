package models;

/**
 * Classe Service
 * Principe SOLID: Single Responsibility
 */
public class Service {
    private String id;
    private String name;
    private String category;
    private double price;
    private int duration; // en minutes
    private String providerId;

    public Service(String id, String name, String category, double price, int duration, String providerId) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.duration = duration;
        this.providerId = providerId;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public int getDuration() {
        return duration;
    }

    public String getProviderId() {
        return providerId;
    }

    @Override
    public String toString() {
        return name + " (" + category + ") - " + price + " DT - " + duration + " min";
    }
}
