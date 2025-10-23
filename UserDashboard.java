import java.awt.*;
import javax.swing.*;

public class UserDashboard extends JFrame {
    private User currentUser;
    
    public UserDashboard(User user) {
        this.currentUser = user;
        
        setTitle("User Dashboard - " + user.getName());
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        // Main panel with gradient
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                Color color1 = new Color(33, 150, 243);
                Color color2 = new Color(13, 71, 161);
                GradientPaint gp = new GradientPaint(0, 0, color1, 0, getHeight(), color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setLayout(new BorderLayout());
        
        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setOpaque(false);
        JLabel headerLabel = new JLabel("👤 Welcome, " + user.getName() + "!");
        headerLabel.setFont(new Font("Arial", Font.BOLD, 28));
        headerLabel.setForeground(Color.WHITE);
        headerPanel.add(headerLabel);
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Center panel with buttons
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        
        JPanel buttonPanel = new JPanel(new GridLayout(5, 2, 20, 20));
        buttonPanel.setOpaque(false);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JButton viewTrainsBtn = createDashboardButton("🚂 View Trains", new Color(76, 175, 80));
        viewTrainsBtn.addActionListener(e -> new ViewTrainsFrame(currentUser));
        buttonPanel.add(viewTrainsBtn);
        
        JButton searchTrainsBtn = createDashboardButton("🔍 Search Trains", new Color(255, 152, 0));
        searchTrainsBtn.addActionListener(e -> new SearchTrainsFrame(currentUser));
        buttonPanel.add(searchTrainsBtn);
        
        JButton checkSeatsBtn = createDashboardButton("💺 Check Seats", new Color(156, 39, 176));
        checkSeatsBtn.addActionListener(e -> new CheckSeatsFrame());
        buttonPanel.add(checkSeatsBtn);
        
        JButton betweenStationsBtn = createDashboardButton("🚉 Between Stations", new Color(0, 150, 136));
        betweenStationsBtn.addActionListener(e -> new BetweenStationsFrame(currentUser));
        buttonPanel.add(betweenStationsBtn);
        
        JButton bookTicketBtn = createDashboardButton("🎫 Book Ticket", new Color(244, 67, 54));
        bookTicketBtn.addActionListener(e -> new BookTicketFrame(currentUser));
        buttonPanel.add(bookTicketBtn);
        
        JButton bookingHistoryBtn = createDashboardButton("📋 Booking History", new Color(33, 150, 243));
        bookingHistoryBtn.addActionListener(e -> new BookingHistoryFrame(currentUser));
        buttonPanel.add(bookingHistoryBtn);
        
        JButton profileBtn = createDashboardButton("👤 View Profile", new Color(121, 85, 72));
        profileBtn.addActionListener(e -> new UserProfileFrame(currentUser, this));
        buttonPanel.add(profileBtn);
        
        JButton updateProfileBtn = createDashboardButton("✏️ Update Profile", new Color(103, 58, 183));
        updateProfileBtn.addActionListener(e -> new UpdateProfileFrame(currentUser, this));
        buttonPanel.add(updateProfileBtn);
        
        JButton changePasswordBtn = createDashboardButton("🔐 Change Password", new Color(63, 81, 181));
        changePasswordBtn.addActionListener(e -> showChangePasswordDialog());
        buttonPanel.add(changePasswordBtn);
        
        JButton logoutBtn = createDashboardButton("🚪 Logout", new Color(96, 125, 139));
        logoutBtn.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to logout?", "Confirm Logout",
                JOptionPane.YES_NO_OPTION);
            if (choice == JOptionPane.YES_OPTION) {
                dispose();
            }
        });
        buttonPanel.add(logoutBtn);
        
        centerPanel.add(buttonPanel, gbc);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        
        add(mainPanel);
        setVisible(true);
    }
    
    private JButton createDashboardButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(200, 60));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(color.brighter());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(color);
            }
        });
        
        return button;
    }
    
    private void showChangePasswordDialog() {
        JDialog dialog = new JDialog(this, "Change Password", true);
        dialog.setSize(400, 250);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(new JLabel("Current Password:"), gbc);
        
        JPasswordField currentPasswordField = new JPasswordField(20);
        gbc.gridx = 1;
        panel.add(currentPasswordField, gbc);
        
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("New Password:"), gbc);
        
        JPasswordField newPasswordField = new JPasswordField(20);
        gbc.gridx = 1;
        panel.add(newPasswordField, gbc);
        
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(new JLabel("Confirm Password:"), gbc);
        
        JPasswordField confirmPasswordField = new JPasswordField(20);
        gbc.gridx = 1;
        panel.add(confirmPasswordField, gbc);
        
        JButton changeBtn = new JButton("Change Password");
        changeBtn.addActionListener(e -> {
            String currentPassword = new String(currentPasswordField.getPassword());
            String newPassword = new String(newPasswordField.getPassword());
            String confirmPassword = new String(confirmPasswordField.getPassword());
            
            if (!newPassword.equals(confirmPassword)) {
                JOptionPane.showMessageDialog(dialog, "Passwords do not match!");
                return;
            }
            
            if (UserServiceGUI.changePassword(currentUser, currentPassword, newPassword)) {
                JOptionPane.showMessageDialog(dialog, "Password changed successfully!");
                dialog.dispose();
            } else {
                JOptionPane.showMessageDialog(dialog, "Invalid current password!");
            }
        });
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        panel.add(changeBtn, gbc);
        
        dialog.add(panel);
        dialog.setVisible(true);
    }
    
    public void refreshUser(User updatedUser) {
        this.currentUser = updatedUser;
        setTitle("User Dashboard - " + updatedUser.getName());
    }
}