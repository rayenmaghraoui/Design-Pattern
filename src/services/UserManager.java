package services;

import models.*;
import java.util.*;

/**
 * DESIGN PATTERN: Singleton
 * Gestionnaire centralisé des utilisateurs
 * Principe SOLID: Single Responsibility - gère uniquement les utilisateurs
 */
public class UserManager {
    private static UserManager instance;
    private Map<String, User> users;
    private User currentUser;

    private UserManager() {
        this.users = new HashMap<>();
        initializeDefaultUsers();
    }

    public static UserManager getInstance() {
        if (instance == null) {
            instance = new UserManager();
        }
        return instance;
    }

    private void initializeDefaultUsers() {
        // Ajout d'utilisateurs par défaut
        Client client1 = new Client("C001", "Ahmed Ben Ali", "ahmed@email.com", "25945630", "pass123");
        Client client2 = new Client("C002", "Sarra Mansouri", "sarra@email.com", "25945630", "pass123");

        Provider provider1 = new Provider("P001", "Salon Belle Vue", "salon@email.com", "71123456", "pass123");
        Provider provider2 = new Provider("P002", "Clean Service", "clean@email.com", "71654321", "pass123");

        Admin admin = new Admin("A001", "Administrateur", "admin@smartbooking.com", "71000000", "admin123");

        users.put(client1.getId(), client1);
        users.put(client2.getId(), client2);
        users.put(provider1.getId(), provider1);
        users.put(provider2.getId(), provider2);
        users.put(admin.getId(), admin);
    }

    public void addUser(User user) {
        users.put(user.getId(), user);
    }

    public User getUser(String id) {
        return users.get(id);
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(users.values());
    }

    public List<Client> getAllClients() {
        List<Client> clients = new ArrayList<>();
        for (User user : users.values()) {
            if (user instanceof Client) {
                clients.add((Client) user);
            }
        }
        return clients;
    }

    public List<Provider> getAllProviders() {
        List<Provider> providers = new ArrayList<>();
        for (User user : users.values()) {
            if (user instanceof Provider) {
                providers.add((Provider) user);
            }
        }
        return providers;
    }

    public User authenticate(String email, String password) {
        for (User user : users.values()) {
            if (user.getEmail().equals(email) && user.getPassword().equals(password)) {
                currentUser = user;
                return user;
            }
        }
        return null;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public void setCurrentUser(User user) {
        this.currentUser = user;
    }

    public void logout() {
        currentUser = null;
    }
}
