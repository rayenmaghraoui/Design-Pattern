package models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Classe Réservation
 */
public class Booking {
    private String id;
    private String clientId;
    private String providerId;
    private String serviceId;
    private String slot;
    private LocalDateTime bookingDate;
    private BookingStatus status;
    private double amount;

    public enum BookingStatus {
        PENDING, CONFIRMED, CANCELLED, COMPLETED
    }

    public Booking(String id, String clientId, String providerId, String serviceId, String slot, double amount) {
        this.id = id;
        this.clientId = clientId;
        this.providerId = providerId;
        this.serviceId = serviceId;
        this.slot = slot;
        this.bookingDate = LocalDateTime.now();
        this.status = BookingStatus.PENDING;
        this.amount = amount;
    }

    public String getId() {
        return id;
    }

    public String getClientId() {
        return clientId;
    }

    public String getProviderId() {
        return providerId;
    }

    public String getServiceId() {
        return serviceId;
    }

    public String getSlot() {
        return slot;
    }

    public LocalDateTime getBookingDate() {
        return bookingDate;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public double getAmount() {
        return amount;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
    }

    public void setSlot(String slot) {
        this.slot = slot;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return "Réservation #" + id + " - " + slot + " - " + amount + " DT - " + status;
    }
}
