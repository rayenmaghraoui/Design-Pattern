package models;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe Client
 */
public class Client extends User {
    private List<Booking> bookings;
    private double walletBalance;

    public Client(String id, String name, String email, String phone, String password) {
        super(id, name, email, phone, password);
        this.bookings = new ArrayList<>();
        this.walletBalance = 1000.0; // Solde initial
    }

    @Override
    public String getUserType() {
        return "CLIENT";
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void addBooking(Booking booking) {
        bookings.add(booking);
    }

    public double getWalletBalance() {
        return walletBalance;
    }

    public void setWalletBalance(double balance) {
        this.walletBalance = balance;
    }
}
