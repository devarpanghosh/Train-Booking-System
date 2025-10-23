import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ViewTrainsFrame extends JFrame {
    private User currentUser;
    
    public ViewTrainsFrame(User user) {
        this.currentUser = user;
        
        setTitle("View All Trains");
        setSize(1200, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        JPanel mainPanel = new JPanel(new BorderLayout());
        
        // Title
        JLabel titleLabel = new JLabel("🚂 All Trains Schedule", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        
        // Table
        String[] columns = {"ID", "Train No", "Train Name", "Source", "Destination", 
                           "Departure", "Arrival", "Total Seats", "Available", "Fare", "Status"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        JTable table = new JTable(model);
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        table.setFont(new Font("Arial", Font.PLAIN, 12));
        
        loadTrains(model);
        
        JScrollPane scrollPane = new JScrollPane(table);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        if (currentUser != null) {
            JButton bookButton = new JButton("Book Ticket");
            bookButton.setBackground(new Color(76, 175, 80));
            bookButton.setForeground(Color.BLACK);
            bookButton.addActionListener(e -> {
                int selectedRow = table.getSelectedRow();
                if (selectedRow >= 0) {
                    int trainId = (int) model.getValueAt(selectedRow, 0);
                    new BookTicketFrame(currentUser, trainId);
                } else {
                    JOptionPane.showMessageDialog(this, "Please select a train!");
                }
            });
            buttonPanel.add(bookButton);
        }
        
        JButton refreshButton = new JButton("Refresh");
        refreshButton.setBackground(new Color(33, 150, 243));
        refreshButton.setForeground(Color.BLACK);
        refreshButton.addActionListener(e -> {
            model.setRowCount(0);
            loadTrains(model);
        });
        buttonPanel.add(refreshButton);
        
        JButton closeButton = new JButton("Close");
        closeButton.setBackground(new Color(244, 67, 54));
        closeButton.setForeground(Color.BLACK);
        closeButton.addActionListener(e -> dispose());
        buttonPanel.add(closeButton);
        
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
        setVisible(true);
    }
    
    private void loadTrains(DefaultTableModel model) {
        String query = "SELECT * FROM trains WHERE status = 'ACTIVE' ORDER BY departure_time";
        
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("train_number"),
                    rs.getString("train_name"),
                    rs.getString("source_station"),
                    rs.getString("destination_station"),
                    rs.getTime("departure_time"),
                    rs.getTime("arrival_time"),
                    rs.getInt("total_seats"),
                    rs.getInt("available_seats"),
                    String.format("₹%.2f", rs.getDouble("fare_per_seat")),
                    rs.getString("status")
                });
            }
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, 
                "Error loading trains: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}