package gui;

import models.*;
import services.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Interface Administrateur
 */
public class AdminFrame extends JFrame {
    private Admin admin;
    private JTabbedPane tabbedPane;

    public AdminFrame(Admin admin) {
        this.admin = admin;
        setTitle("SmartBooking - Administrateur");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
    }

    private void initComponents() {
        tabbedPane = new JTabbedPane();

        tabbedPane.addTab("Utilisateurs", createUsersPanel());
        tabbedPane.addTab("Services", createServicesPanel());
        tabbedPane.addTab("Réservations", createBookingsPanel());
        tabbedPane.addTab("Statistiques", createStatsPanel());

        add(tabbedPane);
    }

    private JPanel createUsersPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] columns = { "ID", "Nom", "Email", "Type" };
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(model);
        loadUsers(model);

        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private void loadUsers(DefaultTableModel model) {
        model.setRowCount(0);
        List<User> users = UserManager.getInstance().getAllUsers();

        for (User user : users) {
            model.addRow(new Object[] {
                    user.getId(),
                    user.getName(),
                    user.getEmail(),
                    user.getUserType()
            });
        }
    }

    private JPanel createServicesPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] columns = { "ID", "Service", "Catégorie", "Prix", "Prestataire" };
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(model);
        loadServices(model);

        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private void loadServices(DefaultTableModel model) {
        model.setRowCount(0);
        List<Service> services = ServiceManager.getInstance().getAllServices();

        for (Service service : services) {
            Provider provider = (Provider) UserManager.getInstance().getUser(service.getProviderId());
            model.addRow(new Object[] {
                    service.getId(),
                    service.getName(),
                    service.getCategory(),
                    service.getPrice() + " DT",
                    provider != null ? provider.getName() : "N/A"
            });
        }
    }

    private JPanel createBookingsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] columns = { "ID", "Client", "Prestataire", "Service", "Montant", "Statut" };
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

        return panel;
    }

    private void loadBookings(DefaultTableModel model) {
        model.setRowCount(0);
        List<Booking> bookings = BookingManager.getInstance().getAllBookings();

        for (Booking booking : bookings) {
            Client client = (Client) UserManager.getInstance().getUser(booking.getClientId());
            Provider provider = (Provider) UserManager.getInstance().getUser(booking.getProviderId());
            Service service = ServiceManager.getInstance().getService(booking.getServiceId());

            model.addRow(new Object[] {
                    booking.getId(),
                    client != null ? client.getName() : "N/A",
                    provider != null ? provider.getName() : "N/A",
                    service != null ? service.getName() : "N/A",
                    booking.getAmount() + " DT",
                    booking.getStatus()
            });
        }
    }

    private JPanel createStatsPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        int totalClients = UserManager.getInstance().getAllClients().size();
        int totalProviders = UserManager.getInstance().getAllProviders().size();
        int totalServices = ServiceManager.getInstance().getAllServices().size();
        int totalBookings = BookingManager.getInstance().getAllBookings().size();

        double totalRevenue = 0;
        for (Booking booking : BookingManager.getInstance().getAllBookings()) {
            if (booking.getStatus() == Booking.BookingStatus.CONFIRMED ||
                    booking.getStatus() == Booking.BookingStatus.COMPLETED) {
                totalRevenue += booking.getAmount();
            }
        }

        JLabel titleLabel = new JLabel("Statistiques de la plateforme");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(titleLabel);
        panel.add(Box.createRigidArea(new Dimension(0, 30)));

        panel.add(new JLabel("Nombre total de clients: " + totalClients));
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(new JLabel("Nombre total de prestataires: " + totalProviders));
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(new JLabel("Nombre total de services: " + totalServices));
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(new JLabel("Nombre total de réservations: " + totalBookings));
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(new JLabel("Revenu total: " + String.format("%.2f", totalRevenue) + " DT"));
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
