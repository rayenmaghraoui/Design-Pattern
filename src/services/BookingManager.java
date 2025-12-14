package services;

import models.*;
import observer.*;
import strategy.*;
import java.util.*;

/**
 * DESIGN PATTERN: Singleton
 * Gestionnaire centralisé des réservations
 */
public class BookingManager {
    private static BookingManager instance;
    private Map<String, Booking> bookings;
    private int bookingCounter = 1;
    private NotificationManager notificationManager;

    private BookingManager() {
        this.bookings = new HashMap<>();
        this.notificationManager = new NotificationManager();
    }

    public static BookingManager getInstance() {
        if (instance == null) {
            instance = new BookingManager();
        }
        return instance;
    }

    public Booking createBooking(Client client, Provider provider, Service service, String slot,
            PaymentStrategy paymentStrategy) {
        String bookingId = generateBookingId();
        Booking booking = new Booking(bookingId, client.getId(), provider.getId(), service.getId(), slot,
                service.getPrice());

        // Traiter le paiement
        if (paymentStrategy.pay(service.getPrice())) {
            booking.setStatus(Booking.BookingStatus.CONFIRMED);
            bookings.put(bookingId, booking);
            client.addBooking(booking);

            // Notifier le client et le prestataire
            setupNotifications(client, provider);
            notificationManager
                    .notifyObservers("Nouvelle réservation confirmée #" + bookingId + " pour " + service.getName());

            return booking;
        }

        return null;
    }

    private void setupNotifications(User client, User provider) {
        notificationManager = new NotificationManager();
        notificationManager.addObserver(new EmailNotification(client.getEmail()));
        notificationManager.addObserver(new SMSNotification(client.getPhone()));
        notificationManager.addObserver(new InAppNotification(client.getId()));
        notificationManager.addObserver(new EmailNotification(provider.getEmail()));
    }

    public boolean cancelBooking(String bookingId) {
        Booking booking = bookings.get(bookingId);
        if (booking != null && booking.getStatus() == Booking.BookingStatus.CONFIRMED) {
            booking.setStatus(Booking.BookingStatus.CANCELLED);

            // Notifier l'annulation
            Client client = (Client) UserManager.getInstance().getUser(booking.getClientId());
            Provider provider = (Provider) UserManager.getInstance().getUser(booking.getProviderId());
            setupNotifications(client, provider);
            notificationManager.notifyObservers("Réservation #" + bookingId + " annulée");

            return true;
        }
        return false;
    }

    public boolean modifyBooking(String bookingId, String newSlot) {
        Booking booking = bookings.get(bookingId);
        if (booking != null && booking.getStatus() == Booking.BookingStatus.CONFIRMED) {
            String oldSlot = booking.getSlot();
            booking.setSlot(newSlot);

            // Notifier la modification
            Client client = (Client) UserManager.getInstance().getUser(booking.getClientId());
            Provider provider = (Provider) UserManager.getInstance().getUser(booking.getProviderId());
            setupNotifications(client, provider);
            notificationManager
                    .notifyObservers("Réservation #" + bookingId + " modifiée: " + oldSlot + " → " + newSlot);

            return true;
        }
        return false;
    }

    public Booking getBooking(String id) {
        return bookings.get(id);
    }

    public List<Booking> getBookingsByClient(String clientId) {
        List<Booking> result = new ArrayList<>();
        for (Booking booking : bookings.values()) {
            if (booking.getClientId().equals(clientId)) {
                result.add(booking);
            }
        }
        return result;
    }

    public List<Booking> getBookingsByProvider(String providerId) {
        List<Booking> result = new ArrayList<>();
        for (Booking booking : bookings.values()) {
            if (booking.getProviderId().equals(providerId)) {
                result.add(booking);
            }
        }
        return result;
    }

    public List<Booking> getAllBookings() {
        return new ArrayList<>(bookings.values());
    }

    private String generateBookingId() {
        return "B" + String.format("%03d", bookingCounter++);
    }
}
