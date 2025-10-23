import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class AddTrainFrame extends JFrame {

    public AddTrainFrame() {
        setTitle("Add New Train");
        setSize(500, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Add New Train");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        mainPanel.add(titleLabel, gbc);

        gbc.gridwidth = 1;

        // Train Number
        gbc.gridx = 0;
        gbc.gridy = 1;
        mainPanel.add(new JLabel("Train Number:"), gbc);

        JTextField trainNumberField = new JTextField(20);
        gbc.gridx = 1;
        mainPanel.add(trainNumberField, gbc);

        // Train Name
        gbc.gridx = 0;
        gbc.gridy = 2;
        mainPanel.add(new JLabel("Train Name:"), gbc);

        JTextField trainNameField = new JTextField(20);
        gbc.gridx = 1;
        mainPanel.add(trainNameField, gbc);

        // Source Station
        gbc.gridx = 0;
        gbc.gridy = 3;
        mainPanel.add(new JLabel("Source Station:"), gbc);

        JTextField sourceField = new JTextField(20);
        gbc.gridx = 1;
        mainPanel.add(sourceField, gbc);

        // Destination Station
        gbc.gridx = 0;
        gbc.gridy = 4;
        mainPanel.add(new JLabel("Destination Station:"), gbc);

        JTextField destinationField = new JTextField(20);
        gbc.gridx = 1;
        mainPanel.add(destinationField, gbc);

        // Departure Time
        gbc.gridx = 0;
        gbc.gridy = 5;
        mainPanel.add(new JLabel("Departure Time (HH:MM:SS):"), gbc);

        JTextField departureTimeField = new JTextField(20);
        departureTimeField.setText("08:00:00");
        gbc.gridx = 1;
        mainPanel.add(departureTimeField, gbc);

        // Arrival Time
        gbc.gridx = 0;
        gbc.gridy = 6;
        mainPanel.add(new JLabel("Arrival Time (HH:MM:SS):"), gbc);

        JTextField arrivalTimeField = new JTextField(20);
        arrivalTimeField.setText("20:00:00");
        gbc.gridx = 1;
        mainPanel.add(arrivalTimeField, gbc);

        // Total Seats
        gbc.gridx = 0;
        gbc.gridy = 7;
        mainPanel.add(new JLabel("Total Seats:"), gbc);

        JSpinner seatsSpinner = new JSpinner(new SpinnerNumberModel(100, 10, 500, 10));
        gbc.gridx = 1;
        mainPanel.add(seatsSpinner, gbc);

        // Fare Per Seat
        gbc.gridx = 0;
        gbc.gridy = 8;
        mainPanel.add(new JLabel("Fare Per Seat:"), gbc);

        JSpinner fareSpinner = new JSpinner(new SpinnerNumberModel(1000.0, 100.0, 10000.0, 100.0));
        gbc.gridx = 1;
        mainPanel.add(fareSpinner, gbc);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());

        JButton addButton = new JButton("Add Train");
        addButton.setBackground(new Color(76, 175, 80));
        addButton.setForeground(Color.WHITE);
        addButton.addActionListener(e -> {
            if (validateFields(trainNumberField, trainNameField, sourceField,
                    destinationField, departureTimeField, arrivalTimeField)) {

                boolean success = addTrainToDatabase(
                        trainNumberField.getText(),
                        trainNameField.getText(),
                        sourceField.getText(),
                        destinationField.getText(),
                        departureTimeField.getText(),
                        arrivalTimeField.getText(),
                        (int) seatsSpinner.getValue(),
                        (double) fareSpinner.getValue()
                );

                if (success) {
                    JOptionPane.showMessageDialog(this, "Train added successfully!");
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Failed to add train. Check if train number already exists.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        buttonPanel.add(addButton);

        JButton cancelButton = new JButton("Cancel");
        cancelButton.setBackground(new Color(244, 67, 54));
        cancelButton.setForeground(Color.WHITE);
        cancelButton.addActionListener(e -> dispose());
        buttonPanel.add(cancelButton);

        gbc.gridx = 0;
        gbc.gridy = 9;
        gbc.gridwidth = 2;
        mainPanel.add(buttonPanel, gbc);

        add(new JScrollPane(mainPanel));
        setVisible(true);
    }

    private boolean validateFields(JTextField... fields) {
        for (JTextField field : fields) {
            if (field.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "All fields are required!",
                        "Validation Error",
                        JOptionPane.ERROR_MESSAGE);
                return false;
            }
        }
        return true;
    }

    private boolean addTrainToDatabase(String number, String name, String source, String destination,
                                       String departure, String arrival, int seats, double fare) {
        String url = "jdbc:mysql://localhost:3306/train_booking_db"; // Update DB name
        String user = "root"; // Update username
        String password = "Root@123"; // Update password

        String query = "INSERT INTO trains (train_number, train_name, source, destination, departure_time, arrival_time, total_seats, fare_per_seat) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pst = conn.prepareStatement(query)) {

            pst.setString(1, number);
            pst.setString(2, name);
            pst.setString(3, source);
            pst.setString(4, destination);
            pst.setString(5, departure);
            pst.setString(6, arrival);
            pst.setInt(7, seats);
            pst.setDouble(8, fare);

            int rows = pst.executeUpdate();
            return rows > 0;

        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    
}
