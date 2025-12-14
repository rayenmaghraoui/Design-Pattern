package models;

/**
 * Classe abstraite représentant un utilisateur
 * Principe SOLID: Single Responsibility - gère uniquement les données
 * utilisateur
 */
public abstract class User {
    private String id;
    private String name;
    private String email;
    private String phone;
    private String password;

    public User(String id, String name, String email, String phone, String password) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.password = password;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getPassword() {
        return password;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public abstract String getUserType();
}
