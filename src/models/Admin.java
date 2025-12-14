package models;

/**
 * Classe Administrateur
 */
public class Admin extends User {

    public Admin(String id, String name, String email, String phone, String password) {
        super(id, name, email, phone, password);
    }

    @Override
    public String getUserType() {
        return "ADMIN";
    }
}
