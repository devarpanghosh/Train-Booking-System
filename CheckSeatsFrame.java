import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

class CheckSeatsFrame extends JFrame {
    public CheckSeatsFrame() {
        setTitle("Check Seat Availability");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        JPanel mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        JLabel titleLabel = new JLabel("💺 Check Seat Availability");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        mainPanel.add(titleLabel, gbc);
        
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        mainPanel.add(new JLabel("Enter Train Number:"), gbc);
        
        JTextField trainNoField = new JTextField(20);
        gbc.gridx = 1;
        mainPanel.add(trainNoField, gbc);
        
        JButton checkButton = new JButton("Check Availability");
        checkButton.setBackground(new Color(76, 175, 80));
        checkButton.setForeground(Color.WHITE);
        checkButton.addActionListener(e -> {
            String trainNo = trainNoField.getText().trim();
            if (!trainNo.isEmpty()) {
                checkSeats(trainNo);
            }
        });
        
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        mainPanel.add(checkButton, gbc);
        
        add(mainPanel);
        setVisible(true);
    }
    
    private void checkSeats(String trainNumber) {
        String query = "SELECT train_name, source_station, destination_station, " +
                      "total_seats, available_seats, status FROM trains WHERE train_number = ?";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, trainNumber);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                String message = String.format(
                    "Train: %s\nRoute: %s → %s\nTotal Seats: %d\nAvailable Seats: %d\nStatus: %s",
                    rs.getString("train_name"),
                    rs.getString("source_station"),
                    rs.getString("destination_station"),
                    rs.getInt("total_seats"),
                    rs.getInt("available_seats"),
                    rs.getString("status")
                );
                JOptionPane.showMessageDialog(this, message, "Seat Availability", 
                    JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Train not found!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}