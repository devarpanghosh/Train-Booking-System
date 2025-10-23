
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

class SearchTrainsFrame extends JFrame {
    private User currentUser;

    public SearchTrainsFrame(User user) {
        this.currentUser = user;

        setTitle("Search Trains");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout());

        // Search panel
        JPanel searchPanel = new JPanel(new FlowLayout());
        searchPanel.add(new JLabel("Search by:"));

        JRadioButton trainNoRadio = new JRadioButton("Train Number", true);
        JRadioButton trainNameRadio = new JRadioButton("Train Name");
        ButtonGroup group = new ButtonGroup();
        group.add(trainNoRadio);
        group.add(trainNameRadio);

        searchPanel.add(trainNoRadio);
        searchPanel.add(trainNameRadio);

        JTextField searchField = new JTextField(20);
        searchPanel.add(searchField);

        JButton searchButton = new JButton("Search");
        searchButton.setBackground(new Color(33, 150, 243));
        searchButton.setForeground(Color.WHITE);

        searchPanel.add(searchButton);

        mainPanel.add(searchPanel, BorderLayout.NORTH);

        // Results table
        String[] columns = {"ID", "Train No", "Train Name", "Source", "Destination", "Departure", "Available", "Fare"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        searchButton.addActionListener(e -> {
            model.setRowCount(0);
            String searchText = searchField.getText().trim();
            String field = trainNoRadio.isSelected() ? "train_number" : "train_name";
            searchTrains(model, field, searchText);
        });

        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dispose());
        buttonPanel.add(closeButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }

    private void searchTrains(DefaultTableModel model, String field, String value) {
        String query = "SELECT * FROM trains WHERE " + field + " LIKE ? AND status='ACTIVE'";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, "%" + value + "%");
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("train_number"),
                    rs.getString("train_name"),
                    rs.getString("source_station"),
                    rs.getString("destination_station"),
                    rs.getTime("departure_time"),
                    rs.getInt("available_seats"),
                    String.format("₹%.2f", rs.getDouble("fare_per_seat"))
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}