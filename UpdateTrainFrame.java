import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

// ========== Update Train Frame ==========
class UpdateTrainFrame extends JFrame {
    public UpdateTrainFrame() {
        setTitle("Update Train");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        JPanel mainPanel = new JPanel(new BorderLayout());
        
        // Title
        JLabel titleLabel = new JLabel("✏️ Update Train", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        
        // Table with trains
        String[] columns = {"ID", "Train No", "Train Name", "Source", "Destination", "Fare"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        
        loadActiveTrains(model);
        
        JScrollPane scrollPane = new JScrollPane(table);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        JButton selectButton = new JButton("Select & Update");
        selectButton.setBackground(new Color(255, 152, 0));
        selectButton.setForeground(Color.WHITE);
        selectButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int trainId = (int) model.getValueAt(selectedRow, 0);
                showUpdateDialog(trainId);
            } else {
                JOptionPane.showMessageDialog(this, "Please select a train!");
            }
        });
        buttonPanel.add(selectButton);
        
        JButton closeButton = new JButton("Close");
        closeButton.setBackground(new Color(244, 67, 54));
        closeButton.setForeground(Color.WHITE);
        closeButton.addActionListener(e -> dispose());
        buttonPanel.add(closeButton);
        
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
        setVisible(true);
    }
    
    private void loadActiveTrains(DefaultTableModel model) {
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM trains WHERE status='ACTIVE'")) {
            
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("train_number"),
                    rs.getString("train_name"),
                    rs.getString("source_station"),
                    rs.getString("destination_station"),
                    rs.getDouble("fare_per_seat")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    private void showUpdateDialog(int trainId) {
        String[] options = {"Train Name", "Departure Time", "Arrival Time", "Total Seats", "Fare"};
        String choice = (String) JOptionPane.showInputDialog(this,
            "What do you want to update?", "Update Train",
            JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
        
        if (choice == null) return;
        
        if (choice.equals("Total Seats")) {
            String input = JOptionPane.showInputDialog(this, "Enter new total seats:");
            if (input != null) {
                try {
                    int seats = Integer.parseInt(input);
                    if (AdminServiceGUI.updateTrainSeats(trainId, seats)) {
                        JOptionPane.showMessageDialog(this, "Updated successfully!");
                        dispose();
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(this, "Invalid number!");
                }
            }
        } else if (choice.equals("Fare")) {
            String input = JOptionPane.showInputDialog(this, "Enter new fare per seat:");
            if (input != null) {
                try {
                    double fare = Double.parseDouble(input);
                    if (AdminServiceGUI.updateTrainFare(trainId, fare)) {
                        JOptionPane.showMessageDialog(this, "Updated successfully!");
                        dispose();
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(this, "Invalid number!");
                }
            }
        } else {
            String input = JOptionPane.showInputDialog(this, "Enter new value:");
            if (input != null) {
                String field = choice.equals("Train Name") ? "train_name" :
                              choice.equals("Departure Time") ? "departure_time" : "arrival_time";
                if (AdminServiceGUI.updateTrain(trainId, field, input)) {
                    JOptionPane.showMessageDialog(this, "Updated successfully!");
                    dispose();
                }
            }
        }
    }
}