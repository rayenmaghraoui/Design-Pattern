package gui;

import models.*;
import services.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Interface de connexion
 */
public class LoginFrame extends JFrame {
    private JTextField emailField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JLabel messageLabel;

    public LoginFrame() {
        setTitle("SmartBooking - Connexion");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        // Titre
        JLabel titleLabel = new JLabel("SmartBooking Platform");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 30)));

        // Email
        JPanel emailPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        emailPanel.add(new JLabel("Email:"));
        emailField = new JTextField(20);
        emailPanel.add(emailField);
        mainPanel.add(emailPanel);

        // Password
        JPanel passwordPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        passwordPanel.add(new JLabel("Mot de passe:"));
        passwordField = new JPasswordField(20);
        passwordPanel.add(passwordField);
        mainPanel.add(passwordPanel);

        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        // Button
        loginButton = new JButton("Se connecter");
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleLogin();
            }
        });
        mainPanel.add(loginButton);

        mainPanel.add(Box.createRigidArea(new Dimension(0, 10)));

        // Message
        messageLabel = new JLabel(" ");
        messageLabel.setForeground(Color.RED);
        messageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(messageLabel);

        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        // Info utilisateurs de test
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setBorder(BorderFactory.createTitledBorder("Comptes de test"));

        JLabel info1 = new JLabel("Client: ahmed@email.com / pass123");
        JLabel info2 = new JLabel("Prestataire: salon@email.com / pass123");
        JLabel info3 = new JLabel("Admin: admin@smartbooking.com / admin123");
        info1.setFont(new Font("Arial", Font.PLAIN, 10));
        info2.setFont(new Font("Arial", Font.PLAIN, 10));
        info3.setFont(new Font("Arial", Font.PLAIN, 10));

        infoPanel.add(info1);
        infoPanel.add(info2);
        infoPanel.add(info3);

        mainPanel.add(infoPanel);

        add(mainPanel);
    }

    private void handleLogin() {
        String email = emailField.getText();
        String password = new String(passwordField.getPassword());

        if (email.isEmpty() || password.isEmpty()) {
            messageLabel.setText("Veuillez remplir tous les champs");
            return;
        }

        User user = UserManager.getInstance().authenticate(email, password);

        if (user != null) {
            dispose();

            if (user instanceof Client) {
                new ClientFrame((Client) user).setVisible(true);
            } else if (user instanceof Provider) {
                new ProviderFrame((Provider) user).setVisible(true);
            } else if (user instanceof Admin) {
                new AdminFrame((Admin) user).setVisible(true);
            }
        } else {
            messageLabel.setText("Email ou mot de passe incorrect");
        }
    }
}
