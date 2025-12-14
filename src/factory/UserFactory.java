package factory;

import models.*;

/**
 * DESIGN PATTERN: Factory
 * Crée des instances d'utilisateurs selon le type
 * Principe SOLID: Open/Closed - ouvert à l'extension, fermé à la modification
 */
public class UserFactory {

    public static User createUser(String type, String id, String name, String email, String phone, String password) {
        switch (type.toUpperCase()) {
            case "CLIENT":
                return new Client(id, name, email, phone, password);
            case "PROVIDER":
                return new Provider(id, name, email, phone, password);
            case "ADMIN":
                return new Admin(id, name, email, phone, password);
            default:
                throw new IllegalArgumentException("Type d'utilisateur inconnu: " + type);
        }
    }
}
