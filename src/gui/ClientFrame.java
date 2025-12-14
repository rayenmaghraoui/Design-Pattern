package gui;

import models.*;
import services.*;
import strategy.*;
import decorator.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

/**
 * Interface Client
 */
public class ClientFrame extends JFrame {
    private Client client;
    private JTabbedPane tabbedPane;

    public ClientFrame(Client client) {
        this.client = client;
        setTitle("SmartBooking - Client: " + client.getName());
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
    }

    private void initComponents() {
        tabbedPane = new JTabbedPane();

        // Onglets
        tabbedPane.addTab("Services", createServicesPanel());
        tabbedPane.addTab("Mes Réservations", createBookingsPanel());
        tabbedPane.addTab("Mon Profil", createProfilePanel());

        add(tabbedPane);
    }

    private JPanel createServicesPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Recherche
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField searchField = new JTextField(20);
        JButton searchButton = new JButton("Rechercher");
        JComboBox<String> categoryCombo = new JComboBox<>(new String[] {
                "Tous", "Coiffure", "Ménage", "Maintenance", "Coaching"
        });

        searchPanel.add(new JLabel("Catégorie:"));
        searchPanel.add(categoryCombo);
        searchPanel.add(new JLabel("Recherche:"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);

        panel.add(searchPanel, BorderLayout.NORTH);

        // Liste des services
        String[] columns = { "Service", "Catégorie", "Prix", "Durée", "Prestataire" };
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(model);
        loadServices(model, null);

        searchButton.addActionListener(e -> {
            String keyword = searchField.getText();
            loadServices(model, keyword);
        });

        categoryCombo.addActionListener(e -> {
            String category = (String) categoryCombo.getSelectedItem();
            if (category.equals("Tous")) {
                loadServices(model, null);
            } else {
                loadServicesByCategory(model, category);
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);

        // Bouton de réservation
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton bookButton = new JButton("Réserver");
        bookButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                String serviceName = (String) table.getValueAt(selectedRow, 0);
                Service service = findServiceByName(serviceName);
                if (service != null) {
                    showBookingDialog(service);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Veuillez sélectionner un service");
            }
        });
        buttonPanel.add(bookButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    private void loadServices(DefaultTableModel model, String keyword) {
        model.setRowCount(0);
        List<Service> services;

        if (keyword == null || keyword.isEmpty()) {
            services = ServiceManager.getInstance().getAllServices();
        } else {
            services = ServiceManager.getInstance().searchServices(keyword);
        }

        for (Service service : services) {
            Provider provider = (Provider) UserManager.getInstance().getUser(service.getProviderId());
            model.addRow(new Object[] {
                    service.getName(),
                    service.getCategory(),
                    service.getPrice() + " DT",
                    service.getDuration() + " min",
                    provider != null ? provider.getName() : "N/A"
            });
        }
    }

    private void loadServicesByCategory(DefaultTableModel model, String category) {
        model.setRowCount(0);
        List<Service> services = ServiceManager.getInstance().getServicesByCategory(category);

        for (Service service : services) {
            Provider provider = (Provider) UserManager.getInstance().getUser(service.getProviderId());
            model.addRow(new Object[] {
                    service.getName(),
                    service.getCategory(),
                    service.getPrice() + " DT",
                    service.getDuration() + " min",
                    provider != null ? provider.getName() : "N/A"
            });
        }
    }

    private Service findServiceByName(String name) {
        for (Service service : ServiceManager.getInstance().getAllServices()) {
            if (service.getName().equals(name)) {
                return service;
            }
        }
        return null;
    }

    private void showBookingDialog(Service service) {
        JDialog dialog = new JDialog(this, "Réserver: " + service.getName(), true);
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Service de base
        ServiceComponent serviceComponent = new BasicService(service);

        // Options supplémentaires
        JCheckBox premiumCheck = new JCheckBox("Option Premium (+20 DT)");
        JCheckBox expressCheck = new JCheckBox("Service Express (+15 DT)");

        panel.add(new JLabel("Service: " + service.getName()));
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(premiumCheck);
        panel.add(expressCheck);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));

        // Créneau
        Provider provider = (Provider) UserManager.getInstance().getUser(service.getProviderId());
        JComboBox<String> slotCombo = new JComboBox<>(provider.getAvailableSlots().toArray(new String[0]));
        panel.add(new JLabel("Créneau horaire:"));
        panel.add(slotCombo);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));

        // Méthode de paiement
        JComboBox<String> paymentCombo = new JComboBox<>(new String[] { "Carte Bancaire", "PayPal", "Wallet" });
        panel.add(new JLabel("Méthode de paiement:"));
        panel.add(paymentCombo);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));

        // Prix total
        JLabel priceLabel = new JLabel("Prix total: " + service.getPrice() + " DT");
        priceLabel.setFont(new Font("Arial", Font.BOLD, 14));
        panel.add(priceLabel);

        // Mise à jour du prix
        ActionListener priceUpdater = e -> {
            ServiceComponent current = new BasicService(service);
            if (premiumCheck.isSelected()) {
                current = new PremiumDecorator(current);
            }
            if (expressCheck.isSelected()) {
                current = new ExpressDecorator(current);
            }
            priceLabel.setText("Prix total: " + current.getPrice() + " DT");
        };

        premiumCheck.addActionListener(priceUpdater);
        expressCheck.addActionListener(priceUpdater);

        panel.add(Box.createRigidArea(new Dimension(0, 20)));

        // Boutons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton confirmButton = new JButton("Confirmer");
        JButton cancelButton = new JButton("Annuler");

        confirmButton.addActionListener(e -> {
            ServiceComponent finalService = new BasicService(service);
            if (premiumCheck.isSelected()) {
                finalService = new PremiumDecorator(finalService);
            }
            if (expressCheck.isSelected()) {
                finalService = new ExpressDecorator(finalService);
            }

            String slot = (String) slotCombo.getSelectedItem();
            String paymentMethod = (String) paymentCombo.getSelectedItem();

            PaymentStrategy paymentStrategy = createPaymentStrategy(paymentMethod);

            Booking booking = BookingManager.getInstance().createBooking(
                    client, provider, finalService.getService(), slot, paymentStrategy);

            if (booking != null) {
                JOptionPane.showMessageDialog(dialog,
                        "Réservation confirmée!\nNuméro: " + booking.getId() +
                                "\nMontant: " + finalService.getPrice() + " DT");
                dialog.dispose();
                refreshBookingsPanel();
            } else {
                JOptionPane.showMessageDialog(dialog, "Échec du paiement", "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        });

        cancelButton.addActionListener(e -> dialog.dispose());

        buttonPanel.add(confirmButton);
        buttonPanel.add(cancelButton);
        panel.add(buttonPanel);

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private PaymentStrategy createPaymentStrategy(String method) {
        switch (method) {
            case "Carte Bancaire":
                return new CardPayment("1234567890123456", "123");
            case "PayPal":
                return new PayPalPayment(client.getEmail());
            case "Wallet":
                return new WalletPayment(client);
            default:
                return new CardPayment("0000000000000000", "000");
        }
    }

    private JPanel createBookingsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] columns = { "ID", "Service", "Créneau", "Montant", "Statut" };
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(model);
        loadBookings(model);

        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);

        // Boutons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton cancelButton = new JButton("Annuler");
        JButton modifyButton = new JButton("Modifier");

        cancelButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                String bookingId = (String) table.getValueAt(selectedRow, 0);
                int confirm = JOptionPane.showConfirmDialog(this,
                        "Voulez-vous annuler cette réservation?",
                        "Confirmation", JOptionPane.YES_NO_OPTION);

                if (confirm == JOptionPane.YES_OPTION) {
                    if (BookingManager.getInstance().cancelBooking(bookingId)) {
                        JOptionPane.showMessageDialog(this, "Réservation annulée");
                        loadBookings(model);
                    }
                }
            }
        });

        modifyButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                String bookingId = (String) table.getValueAt(selectedRow, 0);
                Booking booking = BookingManager.getInstance().getBooking(bookingId);

                if (booking != null && booking.getStatus() == Booking.BookingStatus.CONFIRMED) {
                    Provider provider = (Provider) UserManager.getInstance().getUser(booking.getProviderId());
                    String newSlot = (String) JOptionPane.showInputDialog(this,
                            "Nouveau créneau:", "Modifier réservation",
                            JOptionPane.QUESTION_MESSAGE, null,
                            provider.getAvailableSlots().toArray(),
                            booking.getSlot());

                    if (newSlot != null && !newSlot.equals(booking.getSlot())) {
                        BookingManager.getInstance().modifyBooking(bookingId, newSlot);
                        JOptionPane.showMessageDialog(this, "Réservation modifiée");
                        loadBookings(model);
                    }
                }
            }
        });

        buttonPanel.add(modifyButton);
        buttonPanel.add(cancelButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    private void loadBookings(DefaultTableModel model) {
        model.setRowCount(0);
        List<Booking> bookings = client.getBookings();

        for (Booking booking : bookings) {
            Service service = ServiceManager.getInstance().getService(booking.getServiceId());
            model.addRow(new Object[] {
                    booking.getId(),
                    service != null ? service.getName() : "N/A",
                    booking.getSlot(),
                    booking.getAmount() + " DT",
                    booking.getStatus()
            });
        }
    }

    private void refreshBookingsPanel() {
        Component component = tabbedPane.getComponentAt(1);
        if (component instanceof JPanel) {
            tabbedPane.removeTabAt(1);
            tabbedPane.insertTab("Mes Réservations", null, createBookingsPanel(), null, 1);
        }
    }

    private JPanel createProfilePanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("Nom: " + client.getName()));
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(new JLabel("Email: " + client.getEmail()));
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(new JLabel("Téléphone: " + client.getPhone()));
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(new JLabel("Solde Wallet: " + client.getWalletBalance() + " DT"));
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(new JLabel("Nombre de réservations: " + client.getBookings().size()));
        panel.add(Box.createRigidArea(new Dimension(0, 30)));

        JButton logoutButton = new JButton("Se déconnecter");
        logoutButton.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });
        panel.add(logoutButton);

        return panel;
    }
}
