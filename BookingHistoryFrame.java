import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.util.Random;

class BookingHistoryFrame extends JFrame {
    private User currentUser;
    
    public BookingHistoryFrame(User user) {
        this.currentUser = user;
        
        setTitle("Booking History");
        setSize(1200, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        JPanel mainPanel = new JPanel(new BorderLayout());
        
        JLabel titleLabel = new JLabel("📋 My Booking History", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        
        String[] columns = {"PNR", "Train", "Train No", "Journey Date", "From", "To", 
                           "Seats", "Fare", "Status", "Payment"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        JTable table = new JTable(model);
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        
        loadBookings(model);
        
        JScrollPane scrollPane = new JScrollPane(table);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        JButton cancelButton = new JButton("Cancel Selected Booking");
        cancelButton.setBackground(new Color(244, 67, 54));
        cancelButton.setForeground(Color.WHITE);
        cancelButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                String pnr = (String) model.getValueAt(selectedRow, 0);
                String status = (String) model.getValueAt(selectedRow, 8);
                
                if (!status.equals("CONFIRMED")) {
                    JOptionPane.showMessageDialog(this, "Can only cancel confirmed bookings!");
                    return;
                }
                
                int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to cancel this booking?\nPNR: " + pnr,
                    "Confirm Cancellation", JOptionPane.YES_NO_OPTION);
                
                if (confirm == JOptionPane.YES_OPTION) {
                    if (cancelBooking(pnr)) {
                        model.setRowCount(0);
                        loadBookings(model);
                        JOptionPane.showMessageDialog(this, 
                            "Booking cancelled successfully!\nRefund will be processed in 5-7 days.");
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, "Please select a booking!");
            }
        });
        buttonPanel.add(cancelButton);
        
        JButton refreshButton = new JButton("Refresh");
        refreshButton.setBackground(new Color(33, 150, 243));
        refreshButton.setForeground(Color.WHITE);
        refreshButton.addActionListener(e -> {
            model.setRowCount(0);
            loadBookings(model);
        });
        buttonPanel.add(refreshButton);
        
        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dispose());
        buttonPanel.add(closeButton);
        
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
        setVisible(true);
    }
    
    private void loadBookings(DefaultTableModel model) {
        String query = "SELECT b.*, t.train_name, t.train_number, t.source_station, t.destination_station " +
                      "FROM bookings b " +
                      "JOIN trains t ON b.train_id = t.id " +
                      "WHERE b.user_id = ? " +
                      "ORDER BY b.booking_date DESC";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, currentUser.getId());
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("pnr_number"),
                    rs.getString("train_name"),
                    rs.getString("train_number"),
                    rs.getDate("journey_date"),
                    rs.getString("source_station"),
                    rs.getString("destination_station"),
                    rs.getInt("num_seats"),
                    String.format("₹%.2f", rs.getDouble("total_fare")),
                    rs.getString("status"),
                    rs.getString("payment_status")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    private boolean cancelBooking(String pnr) {
        Connection conn = null;
        
        try {
            conn = DatabaseConfig.getConnection();
            
            // Get booking details
            String getBooking = "SELECT train_id, num_seats FROM bookings WHERE pnr_number = ? AND status = 'CONFIRMED'";
            PreparedStatement getStmt = conn.prepareStatement(getBooking);
            getStmt.setString(1, pnr);
            ResultSet rs = getStmt.executeQuery();
            
            if (!rs.next()) {
                return false;
            }
            
            int trainId = rs.getInt("train_id");
            int numSeats = rs.getInt("num_seats");
            
            conn.setAutoCommit(false);
            
            // Update booking status
            String cancelQuery = "UPDATE bookings SET status = 'CANCELLED' WHERE pnr_number = ?";
            PreparedStatement cancelStmt = conn.prepareStatement(cancelQuery);
            cancelStmt.setString(1, pnr);
            cancelStmt.executeUpdate();
            
            // Update available seats
            String updateSeats = "UPDATE trains SET available_seats = available_seats + ? WHERE id = ?";
            PreparedStatement updateStmt = conn.prepareStatement(updateSeats);
            updateStmt.setInt(1, numSeats);
            updateStmt.setInt(2, trainId);
            updateStmt.executeUpdate();
            
            conn.commit();
            return true;
            
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            e.printStackTrace();
            return false;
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
}