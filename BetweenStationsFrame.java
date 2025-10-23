
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

// ========== Between Stations Frame ========== 
class BetweenStationsFrame extends JFrame {
    private User currentUser;

    public BetweenStationsFrame(User user) {
        this.currentUser = user;

        setTitle("Trains Between Stations");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout());

        // Search panel
        JPanel searchPanel = new JPanel(new FlowLayout());
        searchPanel.add(new JLabel("Source:"));
        JTextField sourceField = new JTextField(15);
        searchPanel.add(sourceField);

        searchPanel.add(new JLabel("Destination:"));
        JTextField destField = new JTextField(15);
        searchPanel.add(destField);

        JButton searchButton = new JButton("Search Trains");
        searchButton.setBackground(new Color(33, 150, 243));
        searchButton.setForeground(Color.WHITE);
        searchPanel.add(searchButton);

        mainPanel.add(searchPanel, BorderLayout.NORTH);

        // Results table
        String[] columns = {"ID", "Train No", "Train Name", "Departure", "Arrival", "Available", "Fare"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        searchButton.addActionListener(e -> {
            model.setRowCount(0);
            searchTrains(model, sourceField.getText(), destField.getText());
        });

        JPanel buttonPanel = new JPanel(new FlowLayout());

        if (currentUser != null) {
            JButton bookButton = new JButton("Book Selected");
            bookButton.setBackground(new Color(76, 175, 80));
            bookButton.setForeground(Color.WHITE);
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

        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dispose());
        buttonPanel.add(closeButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }

    private void searchTrains(DefaultTableModel model, String source, String dest) {
        String query = "SELECT * FROM trains WHERE source_station LIKE ? AND destination_station LIKE ? " +
                      "AND status='ACTIVE'";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, "%" + source + "%");
            pstmt.setString(2, "%" + dest + "%");
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("train_number"),
                    rs.getString("train_name"),
                    rs.getTime("departure_time"),
                    rs.getTime("arrival_time"),
                    rs.getInt("available_seats"),
                    String.format("₹%.2f", rs.getDouble("fare_per_seat"))
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}