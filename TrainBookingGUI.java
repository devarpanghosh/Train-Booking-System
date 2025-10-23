import javax.swing.*;
import java.awt.*;

public class TrainBookingGUI {
    private static JFrame mainFrame;
    public static void main(String[] args) {
        try {
            // Set Look and Feel
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            
            // Initialize database
            DatabaseConfig.initializeDatabase();
            
            // Create and show GUI on Event Dispatch Thread
            SwingUtilities.invokeLater(() -> {
                createAndShowGUI();
            });
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, 
                "Error initializing application: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    private static void createAndShowGUI() {
        mainFrame = new JFrame("Train Ticket Booking System");
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setSize(1200, 700);
        mainFrame.setLocationRelativeTo(null);
        
        // Create main panel with gradient background
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                int w = getWidth();
                int h = getHeight();
                Color color1 = new Color(33, 150, 243);
                Color color2 = new Color(13, 71, 161);
                GradientPaint gp = new GradientPaint(0, 0, color1, 0, h, color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, w, h);
            }
        };
        mainPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        // Title
        JLabel titleLabel = new JLabel("🚂 Train Ticket Booking System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 36));
        titleLabel.setForeground(Color.WHITE);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        mainPanel.add(titleLabel, gbc);
        
        // Welcome panel
        JPanel welcomePanel = new JPanel();
        welcomePanel.setBackground(new Color(255, 255, 255, 230));
        welcomePanel.setLayout(new GridBagLayout());
        welcomePanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(13, 71, 161), 2),
            BorderFactory.createEmptyBorder(30, 50, 30, 50)
        ));
        
        GridBagConstraints wgbc = new GridBagConstraints();
        wgbc.insets = new Insets(15, 15, 15, 15);
        wgbc.fill = GridBagConstraints.HORIZONTAL;
        
        JLabel welcomeLabel = new JLabel("Welcome! Please select an option:");
        welcomeLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        wgbc.gridx = 0;
        wgbc.gridy = 0;
        wgbc.gridwidth = 2;
        welcomePanel.add(welcomeLabel, wgbc);
        
        // Admin Login Button
        JButton adminBtn = createStyledButton("👨‍💼 Admin Login", new Color(76, 175, 80));
        adminBtn.addActionListener(e -> showAdminLogin());
        wgbc.gridx = 0;
        wgbc.gridy = 1;
        wgbc.gridwidth = 1;
        welcomePanel.add(adminBtn, wgbc);
        
        // User Login Button
        JButton userLoginBtn = createStyledButton("👤 User Login", new Color(33, 150, 243));
        userLoginBtn.addActionListener(e -> showUserLogin());
        wgbc.gridx = 1;
        wgbc.gridy = 1;
        welcomePanel.add(userLoginBtn, wgbc);
        
        // Register Button
        JButton registerBtn = createStyledButton("📝 Register New User", new Color(156, 39, 176));
        registerBtn.addActionListener(e -> showUserRegistration());
        wgbc.gridx = 0;
        wgbc.gridy = 2;
        welcomePanel.add(registerBtn, wgbc);
        
        // View Schedule Button
        JButton scheduleBtn = createStyledButton("📅 View Train Schedule", new Color(255, 152, 0));
        scheduleBtn.addActionListener(e -> new ViewTrainsFrame(null));
        wgbc.gridx = 1;
        wgbc.gridy = 2;
        welcomePanel.add(scheduleBtn, wgbc);
        
        // Exit Button
        JButton exitBtn = createStyledButton("🚪 Exit", new Color(244, 67, 54));
        exitBtn.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(mainFrame,
                "Are you sure you want to exit?", "Confirm Exit",
                JOptionPane.YES_NO_OPTION);
            if (choice == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });
        wgbc.gridx = 0;
        wgbc.gridy = 3;
        wgbc.gridwidth = 2;
        welcomePanel.add(exitBtn, wgbc);
        
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.CENTER;
        mainPanel.add(welcomePanel, gbc);
        
        mainFrame.add(mainPanel);
        mainFrame.setVisible(true);
    }
    
    private static JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(280, 50));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Hover effect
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
    
    private static void showAdminLogin() {
        JDialog loginDialog = new JDialog(mainFrame, "Admin Login", true);
        loginDialog.setSize(400, 300);
        loginDialog.setLocationRelativeTo(mainFrame);
        
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        JLabel titleLabel = new JLabel("Admin Login");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);
        
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        panel.add(new JLabel("Username:"), gbc);
        
        JTextField usernameField = new JTextField(20);
        gbc.gridx = 1;
        panel.add(usernameField, gbc);
        
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(new JLabel("Password:"), gbc);
        
        JPasswordField passwordField = new JPasswordField(20);
        gbc.gridx = 1;
        panel.add(passwordField, gbc);
        
        JButton loginBtn = createStyledButton("Login", new Color(76, 175, 80));
        loginBtn.addActionListener(e -> {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());
            
            if (AdminService.login(username, password)) {
                loginDialog.dispose();
                new AdminDashboard();
            } else {
                JOptionPane.showMessageDialog(loginDialog,
                    "Invalid credentials!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        panel.add(loginBtn, gbc);
        
        loginDialog.add(panel);
        loginDialog.setVisible(true);
    }
    
    private static void showUserLogin() {
        JDialog loginDialog = new JDialog(mainFrame, "User Login", true);
        loginDialog.setSize(400, 300);
        loginDialog.setLocationRelativeTo(mainFrame);
        
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        JLabel titleLabel = new JLabel("User Login");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);
        
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        panel.add(new JLabel("Email:"), gbc);
        
        JTextField emailField = new JTextField(20);
        gbc.gridx = 1;
        panel.add(emailField, gbc);
        
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(new JLabel("Password:"), gbc);
        
        JPasswordField passwordField = new JPasswordField(20);
        gbc.gridx = 1;
        panel.add(passwordField, gbc);
        
        JButton loginBtn = createStyledButton("Login", new Color(33, 150, 243));
        loginBtn.addActionListener(e -> {
            String email = emailField.getText();
            String password = new String(passwordField.getPassword());
            
            User user = UserService.login(email, password);
            if (user != null) {
                loginDialog.dispose();
                new UserDashboard(user);
            } else {
                JOptionPane.showMessageDialog(loginDialog,
                    "Invalid credentials!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        panel.add(loginBtn, gbc);
        
        loginDialog.add(panel);
        loginDialog.setVisible(true);
    }
    
    private static void showUserRegistration() {
        new UserRegistrationFrame();
    }
    
    public static JFrame getMainFrame() {
        return mainFrame;
    }
}