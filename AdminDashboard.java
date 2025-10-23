import java.awt.*;
import javax.swing.*;

public class AdminDashboard extends JFrame {
    
    public AdminDashboard() {
        setTitle("Admin Dashboard");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        // Main panel with gradient
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                Color color1 = new Color(76, 175, 80);
                Color color2 = new Color(27, 94, 32);
                GradientPaint gp = new GradientPaint(0, 0, color1, 0, getHeight(), color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setLayout(new BorderLayout());
        
        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setOpaque(false);
        JLabel headerLabel = new JLabel("👨‍💼 Admin Dashboard");
        headerLabel.setFont(new Font("Arial", Font.BOLD, 28));
        headerLabel.setForeground(Color.WHITE);
        headerPanel.add(headerLabel);
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Center panel with buttons
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Button panel
        JPanel buttonPanel = new JPanel(new GridLayout(4, 2, 20, 20));
        buttonPanel.setOpaque(false);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JButton addTrainBtn = createDashboardButton("➕ Add Train", new Color(33, 150, 243));
        addTrainBtn.addActionListener(e -> new AddTrainFrame());
        buttonPanel.add(addTrainBtn);
        
        JButton updateTrainBtn = createDashboardButton("✏️ Update Train", new Color(255, 152, 0));
        updateTrainBtn.addActionListener(e -> new UpdateTrainFrame());
        buttonPanel.add(updateTrainBtn);
        
        JButton removeTrainBtn = createDashboardButton("🗑️ Remove Train", new Color(244, 67, 54));
        removeTrainBtn.addActionListener(e -> new RemoveTrainFrame());
        buttonPanel.add(removeTrainBtn);
        
        JButton viewTrainsBtn = createDashboardButton("🚂 View All Trains", new Color(156, 39, 176));
        viewTrainsBtn.addActionListener(e -> new ViewTrainsFrame(null));
        buttonPanel.add(viewTrainsBtn);
        
        JButton viewBookingsBtn = createDashboardButton("📋 View Bookings", new Color(0, 150, 136));
        viewBookingsBtn.addActionListener(e -> new ViewAllBookingsFrame());
        buttonPanel.add(viewBookingsBtn);
        
        JButton changePasswordBtn = createDashboardButton("🔐 Change Password", new Color(121, 85, 72));
        changePasswordBtn.addActionListener(e -> showChangePasswordDialog());
        buttonPanel.add(changePasswordBtn);
        
        JButton profileBtn = createDashboardButton("👤 Profile", new Color(103, 58, 183));
        profileBtn.addActionListener(e -> showAdminProfile());
        buttonPanel.add(profileBtn);
        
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
        dialog.setSize(400, 300);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(new JLabel("Username:"), gbc);
        
        JTextField usernameField = new JTextField(20);
        gbc.gridx = 1;
        panel.add(usernameField, gbc);
        
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("Current Password:"), gbc);
        
        JPasswordField currentPasswordField = new JPasswordField(20);
        gbc.gridx = 1;
        panel.add(currentPasswordField, gbc);
        
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(new JLabel("New Password:"), gbc);
        
        JPasswordField newPasswordField = new JPasswordField(20);
        gbc.gridx = 1;
        panel.add(newPasswordField, gbc);
        
        JButton changeBtn = new JButton("Change Password");
        changeBtn.addActionListener(e -> {
            String username = usernameField.getText();
            String currentPassword = new String(currentPasswordField.getPassword());
            String newPassword = new String(newPasswordField.getPassword());
            
            if (AdminService.login(username, currentPassword)) {
                AdminServiceGUI.changePassword(username, newPassword);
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
    
    private void showAdminProfile() {
        JOptionPane.showMessageDialog(this,
            "Admin Profile\n\nUsername: admin\nRole: Administrator\nAccess: Full System Access",
            "Admin Profile", JOptionPane.INFORMATION_MESSAGE);
    }
}