
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

class ViewAllBookingsFrame extends JFrame {
    public ViewAllBookingsFrame() {
        setTitle("View All Bookings");
        setSize(1200, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        JPanel mainPanel = new JPanel(new BorderLayout());
        
        JLabel titleLabel = new JLabel("📋 All Bookings", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        
        String[] columns = {"PNR", "User", "Train", "Journey Date", "Seats", "Fare", "Status", "Payment"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        table.setRowHeight(25);
        
        loadBookings(model);
        
        JScrollPane scrollPane = new JScrollPane(table);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dispose());
        buttonPanel.add(closeButton);
        
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
        setVisible(true);
    }
    
    private void loadBookings(DefaultTableModel model) {
        String query = "SELECT b.*, u.name, t.train_name FROM bookings b " +
                      "JOIN users u ON b.user_id = u.id " +
                      "JOIN trains t ON b.train_id = t.id " +
                      "ORDER BY b.booking_date DESC";
        
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("pnr_number"),
                    rs.getString("name"),
                    rs.getString("train_name"),
                    rs.getDate("journey_date"),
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
}