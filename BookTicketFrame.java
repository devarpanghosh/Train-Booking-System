import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.util.Random;

// ========== Book Ticket Frame ==========
public class BookTicketFrame extends JFrame {
    private User currentUser;
    private int preselectedTrainId = -1;
    
    public BookTicketFrame(User user) {
        this(user, -1);
    }
    
    public BookTicketFrame(User user, int trainId) {
        this.currentUser = user;
        this.preselectedTrainId = trainId;
        
        setTitle("Book Ticket");
        setSize(600, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        JLabel titleLabel = new JLabel("🎫 Book Train Ticket");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        mainPanel.add(titleLabel, gbc);
        
        gbc.gridwidth = 1;
        
        // Train selection
        gbc.gridx = 0;
        gbc.gridy = 1;
        mainPanel.add(new JLabel("Select Train:"), gbc);
        
        JComboBox<String> trainCombo = new JComboBox<>();
        loadTrains(trainCombo);
        gbc.gridx = 1;
        mainPanel.add(trainCombo, gbc);
        
        // Train details panel
        JTextArea trainDetails = new JTextArea(5, 30);
        trainDetails.setEditable(false);
        trainDetails.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        mainPanel.add(new JScrollPane(trainDetails), gbc);
        
        gbc.gridwidth = 1;
        
        // Journey date
        gbc.gridx = 0;
        gbc.gridy = 3;
        mainPanel.add(new JLabel("Journey Date (YYYY-MM-DD):"), gbc);
        
        JTextField dateField = new JTextField(15);
        dateField.setText(java.time.LocalDate.now().plusDays(1).toString());
        gbc.gridx = 1;
        mainPanel.add(dateField, gbc);
        
        // Number of seats
        gbc.gridx = 0;
        gbc.gridy = 4;
        mainPanel.add(new JLabel("Number of Seats:"), gbc);
        
        JSpinner seatsSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 10, 1));
        gbc.gridx = 1;
        mainPanel.add(seatsSpinner, gbc);
        
        // Fare display
        JLabel fareLabel = new JLabel("Total Fare: ₹0.00");
        fareLabel.setFont(new Font("Arial", Font.BOLD, 16));
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        mainPanel.add(fareLabel, gbc);
        
        // Update details on train selection
        trainCombo.addActionListener(e -> {
            String selected = (String) trainCombo.getSelectedItem();
            if (selected != null && !selected.isEmpty()) {
                int selectedTrainId = Integer.parseInt(selected.split(" - ")[0]);
                updateTrainDetails(selectedTrainId, trainDetails, fareLabel, seatsSpinner);
            }
        });
        
        // Update fare on seats change
        seatsSpinner.addChangeListener(e -> {
            String selected = (String) trainCombo.getSelectedItem();
            if (selected != null && !selected.isEmpty()) {
                int selectedTrainId = Integer.parseInt(selected.split(" - ")[0]);
                updateTrainDetails(selectedTrainId, trainDetails, fareLabel, seatsSpinner);
            }
        });
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        JButton bookButton = new JButton("Proceed to Payment");
        bookButton.setBackground(new Color(76, 175, 80));
        bookButton.setForeground(Color.WHITE);
        bookButton.addActionListener(e -> {
            String selected = (String) trainCombo.getSelectedItem();
            if (selected == null || selected.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please select a train!");
                return;
            }
            int selectedTrainId = Integer.parseInt(selected.split(" - ")[0]);
            processBooking(selectedTrainId, dateField.getText(), (int) seatsSpinner.getValue());
        });
        buttonPanel.add(bookButton);
        
        JButton cancelButton = new JButton("Cancel");
        cancelButton.setBackground(new Color(244, 67, 54));
        cancelButton.setForeground(Color.WHITE);
        cancelButton.addActionListener(e -> dispose());
        buttonPanel.add(cancelButton);
        
        gbc.gridy = 6;
        mainPanel.add(buttonPanel, gbc);
        
        add(new JScrollPane(mainPanel));
        
        // Preselect train if specified
        if (preselectedTrainId > 0) {
            for (int i = 0; i < trainCombo.getItemCount(); i++) {
                String item = trainCombo.getItemAt(i);
                if (item.startsWith(preselectedTrainId + " - ")) {
                    trainCombo.setSelectedIndex(i);
                    break;
                }
            }
        }
        
        setVisible(true);
    }
    
    private void loadTrains(JComboBox<String> combo) {
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM trains WHERE status='ACTIVE' AND available_seats > 0")) {
            
            while (rs.next()) {
                String item = rs.getInt("id") + " - " + rs.getString("train_number") + 
                             " (" + rs.getString("train_name") + ")";
                combo.addItem(item);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    private void updateTrainDetails(int trainId, JTextArea detailsArea, JLabel fareLabel, JSpinner seatsSpinner) {
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM trains WHERE id = ?")) {
            
            pstmt.setInt(1, trainId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                String details = String.format(
                    "Train: %s (%s)\nRoute: %s → %s\nDeparture: %s | Arrival: %s\nAvailable Seats: %d\nFare per Seat: ₹%.2f",
                    rs.getString("train_name"),
                    rs.getString("train_number"),
                    rs.getString("source_station"),
                    rs.getString("destination_station"),
                    rs.getTime("departure_time"),
                    rs.getTime("arrival_time"),
                    rs.getInt("available_seats"),
                    rs.getDouble("fare_per_seat")
                );
                detailsArea.setText(details);
                
                int seats = (int) seatsSpinner.getValue();
                double totalFare = rs.getDouble("fare_per_seat") * seats;
                fareLabel.setText(String.format("Total Fare: ₹%.2f", totalFare));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    private void processBooking(int trainId, String journeyDate, int numSeats) {
        // Get train details
        Train train = TrainService.getTrainById(trainId);
        if (train == null) {
            JOptionPane.showMessageDialog(this, "Train not found!");
            return;
        }
        
        if (numSeats > train.getAvailableSeats()) {
            JOptionPane.showMessageDialog(this, "Not enough seats available!");
            return;
        }
        
        double totalFare = train.getFarePerSeat() * numSeats;
        
        // Confirm booking
        int confirm = JOptionPane.showConfirmDialog(this,
            String.format("Confirm booking?\n\nTrain: %s\nSeats: %d\nTotal Fare: ₹%.2f", 
                train.getTrainName(), numSeats, totalFare),
            "Confirm Booking", JOptionPane.YES_NO_OPTION);
        
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }
        
        // Process payment
        if (!showPaymentDialog(totalFare)) {
            return;
        }
        
        // Book ticket
        String pnr = generatePNR();
        
        String bookingQuery = "INSERT INTO bookings (user_id, train_id, booking_date, journey_date, " +
                             "num_seats, total_fare, pnr_number, payment_status) " +
                             "VALUES (?, ?, CURDATE(), ?, ?, ?, ?, 'COMPLETED')";
        
        String updateSeatsQuery = "UPDATE trains SET available_seats = available_seats - ? WHERE id = ?";
        
        Connection conn = null;
        
        try {
            conn = DatabaseConfig.getConnection();
            conn.setAutoCommit(false);
            
            // Insert booking
            try (PreparedStatement pstmt = conn.prepareStatement(bookingQuery)) {
                pstmt.setInt(1, currentUser.getId());
                pstmt.setInt(2, trainId);
                pstmt.setString(3, journeyDate);
                pstmt.setInt(4, numSeats);
                pstmt.setDouble(5, totalFare);
                pstmt.setString(6, pnr);
                pstmt.executeUpdate();
            }
            
            // Update seats
            try (PreparedStatement pstmt = conn.prepareStatement(updateSeatsQuery)) {
                pstmt.setInt(1, numSeats);
                pstmt.setInt(2, trainId);
                pstmt.executeUpdate();
            }
            
            conn.commit();
            
            JOptionPane.showMessageDialog(this,
                String.format("✓ Booking Successful!\n\nPNR: %s\nTrain: %s\nSeats: %d\nFare: ₹%.2f\n\nPayment Status: COMPLETED",
                    pnr, train.getTrainName(), numSeats, totalFare),
                "Booking Confirmed", JOptionPane.INFORMATION_MESSAGE);
            
            dispose();
            
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            JOptionPane.showMessageDialog(this, "Booking failed: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
    
    private boolean showPaymentDialog(double amount) {
        JDialog paymentDialog = new JDialog(this, "Payment Gateway", true);
        paymentDialog.setSize(400, 400);
        paymentDialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        JLabel titleLabel = new JLabel("💳 Payment Gateway");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);
        
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        panel.add(new JLabel("Amount to Pay:"), gbc);
        
        JLabel amountLabel = new JLabel(String.format("₹%.2f", amount));
        amountLabel.setFont(new Font("Arial", Font.BOLD, 16));
        gbc.gridx = 1;
        panel.add(amountLabel, gbc);
        
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        panel.add(new JLabel("Select Payment Method:"), gbc);
        
        JRadioButton cardRadio = new JRadioButton("Credit/Debit Card", true);
        JRadioButton upiRadio = new JRadioButton("UPI");
        JRadioButton netBankingRadio = new JRadioButton("Net Banking");
        
        ButtonGroup group = new ButtonGroup();
        group.add(cardRadio);
        group.add(upiRadio);
        group.add(netBankingRadio);
        
        gbc.gridy = 3;
        panel.add(cardRadio, gbc);
        gbc.gridy = 4;
        panel.add(upiRadio, gbc);
        gbc.gridy = 5;
        panel.add(netBankingRadio, gbc);
        
        // Payment details panel
        JPanel detailsPanel = new JPanel(new GridBagLayout());
        GridBagConstraints dgbc = new GridBagConstraints();
        dgbc.insets = new Insets(5, 5, 5, 5);
        dgbc.fill = GridBagConstraints.HORIZONTAL;
        
        JLabel detailLabel = new JLabel("Card Number:");
        JTextField detailField = new JTextField(20);
        
        dgbc.gridx = 0;
        dgbc.gridy = 0;
        detailsPanel.add(detailLabel, dgbc);
        dgbc.gridx = 1;
        detailsPanel.add(detailField, dgbc);
        
        cardRadio.addActionListener(e -> {
            detailLabel.setText("Card Number:");
            detailField.setText("");
        });
        upiRadio.addActionListener(e -> {
            detailLabel.setText("UPI ID:");
            detailField.setText("");
        });
        netBankingRadio.addActionListener(e -> {
            detailLabel.setText("Bank Name:");
            detailField.setText("");
        });
        
        gbc.gridy = 6;
        panel.add(detailsPanel, gbc);
        
        boolean[] paymentSuccess = {false};
        
        JButton payButton = new JButton("Pay Now");
        payButton.setBackground(new Color(76, 175, 80));
        payButton.setForeground(Color.WHITE);
        payButton.addActionListener(e -> {
            if (detailField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(paymentDialog, "Please enter payment details!");
                return;
            }
            
            JOptionPane.showMessageDialog(paymentDialog, "Processing payment...");
            
            try {
                Thread.sleep(1000);
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }
            
            JOptionPane.showMessageDialog(paymentDialog, "✓ Payment Successful!");
            paymentSuccess[0] = true;
            paymentDialog.dispose();
        });
        
        gbc.gridy = 7;
        panel.add(payButton, gbc);
        
        paymentDialog.add(panel);
        paymentDialog.setVisible(true);
        
        return paymentSuccess[0];
    }
    
    private String generatePNR() {
        return "PNR" + System.currentTimeMillis() + new Random().nextInt(1000);
    }
}
