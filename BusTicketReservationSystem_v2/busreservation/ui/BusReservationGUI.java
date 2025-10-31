package busreservation.ui;

import busreservation.model.Ticket;
import busreservation.service.TicketManager;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class BusReservationGUI extends JFrame {
    private TicketManager manager = new TicketManager();

    public BusReservationGUI() {
        setTitle("Bus Ticket Reservation System");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.add("Book Ticket", createBookPanel());
        tabs.add("Cancel Ticket", createCancelPanel());
        tabs.add("View Tickets", createViewPanel());

        add(tabs);
    }

    private JPanel createBookPanel() {
        JPanel panel = new JPanel(new GridLayout(7, 2, 5, 5));
        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField sourceField = new JTextField();
        JTextField destField = new JTextField();
        JTextField dateField = new JTextField();
        JTextField seatField = new JTextField();

        JButton bookButton = new JButton("Book Ticket");
        bookButton.addActionListener(e -> {
            Ticket ticket = new Ticket(idField.getText(), nameField.getText(), sourceField.getText(),
                    destField.getText(), dateField.getText(), seatField.getText());
            manager.addTicket(ticket);
            JOptionPane.showMessageDialog(this, "Ticket booked successfully!");
        });

        panel.add(new JLabel("Ticket ID:"));
        panel.add(idField);
        panel.add(new JLabel("Passenger Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Source:"));
        panel.add(sourceField);
        panel.add(new JLabel("Destination:"));
        panel.add(destField);
        panel.add(new JLabel("Date (YYYY-MM-DD):"));
        panel.add(dateField);
        panel.add(new JLabel("Seat Number:"));
        panel.add(seatField);
        panel.add(new JLabel(""));
        panel.add(bookButton);
        return panel;
    }

    private JPanel createCancelPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 2, 5, 5));
        JTextField cancelIdField = new JTextField();
        JButton cancelButton = new JButton("Cancel Ticket");
        cancelButton.addActionListener(e -> {
            manager.cancelTicket(cancelIdField.getText());
            JOptionPane.showMessageDialog(this, "Ticket cancelled successfully!");
        });

        panel.add(new JLabel("Enter Ticket ID to cancel:"));
        panel.add(cancelIdField);
        panel.add(new JLabel(""));
        panel.add(cancelButton);
        return panel;
    }

    private JPanel createViewPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JTextArea displayArea = new JTextArea();
        displayArea.setEditable(false);
        JButton refreshButton = new JButton("Refresh");

        refreshButton.addActionListener(e -> {
            List<Ticket> tickets = manager.loadTickets();
            displayArea.setText("");
            for (Ticket t : tickets) displayArea.append(t.toString() + "\n");
        });

        panel.add(new JScrollPane(displayArea), BorderLayout.CENTER);
        panel.add(refreshButton, BorderLayout.SOUTH);
        return panel;
    }
}
