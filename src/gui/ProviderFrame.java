package gui;

import models.*;
import services.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Interface Prestataire
 */
public class ProviderFrame extends JFrame {
    private Provider provider;
    private JTabbedPane tabbedPane;

    public ProviderFrame(Provider provider) {
        this.provider = provider;
        setTitle("SmartBooking - Prestataire: " + provider.getName());
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
    }

    private void initComponents() {
        tabbedPane = new JTabbedPane();

        tabbedPane.addTab("Mes Services", createServicesPanel());
        tabbedPane.addTab("Réservations reçues", createBookingsPanel());
        tabbedPane.addTab("Mon Profil", createProfilePanel());

        add(tabbedPane);
    }

    private JPanel createServicesPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] columns = { "Service", "Catégorie", "Prix", "Durée" };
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

        JPanel infoPanel = new JPanel();
        infoPanel.add(new JLabel("Mes services proposés"));
        panel.add(infoPanel, BorderLayout.NORTH);

        return panel;
    }

    private void loadServices(DefaultTableModel model) {
        model.setRowCount(0);
        List<Service> services = ServiceManager.getInstance().getServicesByProvider(provider.getId());

        for (Service service : services) {
            model.addRow(new Object[] {
                    service.getName(),
                    service.getCategory(),
                    service.getPrice() + " DT",
                    service.getDuration() + " min"
            });
        }
    }

    private JPanel createBookingsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] columns = { "ID", "Client", "Service", "Créneau", "Montant", "Statut" };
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
        List<Booking> bookings = BookingManager.getInstance().getBookingsByProvider(provider.getId());

        for (Booking booking : bookings) {
            Client client = (Client) UserManager.getInstance().getUser(booking.getClientId());
            Service service = ServiceManager.getInstance().getService(booking.getServiceId());

            model.addRow(new Object[] {
                    booking.getId(),
                    client != null ? client.getName() : "N/A",
                    service != null ? service.getName() : "N/A",
                    booking.getSlot(),
                    booking.getAmount() + " DT",
                    booking.getStatus()
            });
        }
    }

    private JPanel createProfilePanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("Nom: " + provider.getName()));
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(new JLabel("Email: " + provider.getEmail()));
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(new JLabel("Téléphone: " + provider.getPhone()));
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(new JLabel("Note: " + provider.getRating() + "/5"));
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(new JLabel("Nombre de services: " + provider.getServices().size()));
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
