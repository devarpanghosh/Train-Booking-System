import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
class UpdateProfileFrame extends JFrame {
    public UpdateProfileFrame(User user, UserDashboard dashboard) {
        setTitle("Update Profile");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        JPanel mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        JLabel titleLabel = new JLabel("✏️ Update Profile");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        mainPanel.add(titleLabel, gbc);
        
        gbc.gridwidth = 1;
        
        // Name
        gbc.gridx = 0;
        gbc.gridy = 1;
        mainPanel.add(new JLabel("Name:"), gbc);
        
        JTextField nameField = new JTextField(user.getName(), 20);
        gbc.gridx = 1;
        mainPanel.add(nameField, gbc);
        
        // Phone
        gbc.gridx = 0;
        gbc.gridy = 2;
        mainPanel.add(new JLabel("Phone:"), gbc);
        
        JTextField phoneField = new JTextField(user.getPhone(), 20);
        gbc.gridx = 1;
        mainPanel.add(phoneField, gbc);
        
        // Address
        gbc.gridx = 0;
        gbc.gridy = 3;
        mainPanel.add(new JLabel("Address:"), gbc);
        
        JTextArea addressArea = new JTextArea(user.getAddress(), 3, 20);
        addressArea.setLineWrap(true);
        JScrollPane addressScroll = new JScrollPane(addressArea);
        gbc.gridx = 1;
        mainPanel.add(addressScroll, gbc);
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        JButton updateButton = new JButton("Update");
        updateButton.setBackground(new Color(76, 175, 80));
        updateButton.setForeground(Color.WHITE);
        updateButton.addActionListener(e -> {
            UserServiceGUI.updateUserProfile(user, "name", nameField.getText());
            UserServiceGUI.updateUserProfile(user, "phone", phoneField.getText());
            UserServiceGUI.updateUserProfile(user, "address", addressArea.getText());
            
            user.setName(nameField.getText());
            user.setPhone(phoneField.getText());
            user.setAddress(addressArea.getText());
            
            dashboard.refreshUser(user);
            
            JOptionPane.showMessageDialog(this, "Profile updated successfully!");
            dispose();
        });
        buttonPanel.add(updateButton);
        
        JButton cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(e -> dispose());
        buttonPanel.add(cancelButton);
        
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        mainPanel.add(buttonPanel, gbc);
        
        add(mainPanel);
        setVisible(true);
    }
}
