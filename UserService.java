import java.sql.*;
import java.util.Scanner;

public class UserService {
    private static final Scanner scanner = new Scanner(System.in);
    
    public static boolean register(String name, String email, String password, String phone, String address) {
        String query = "INSERT INTO users (name, email, password, phone, address) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, name);
            pstmt.setString(2, email);
            pstmt.setString(3, password);
            pstmt.setString(4, phone);
            pstmt.setString(5, address);
            
            int rows = pstmt.executeUpdate();
            return rows > 0;
            
        } catch (SQLException e) {
            System.err.println("Registration error: " + e.getMessage());
            return false;
        }
    }

    public static User login(String email, String password) {
        String query = "SELECT * FROM users WHERE email = ? AND password = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, email);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String phone = rs.getString("phone");
                String address = rs.getString("address");
                return new User(id, name, email, phone, address);
            }
        } catch (SQLException e) {
            System.err.println("Login error: " + e.getMessage());
        }
        return null;
    }

    public static void viewProfile(User user) {
        System.out.println("\n===== USER PROFILE =====");
        System.out.println("ID: " + user.getId());
        System.out.println("Name: " + user.getName());
        System.out.println("Email: " + user.getEmail());
        System.out.println("Phone: " + user.getPhone());
        System.out.println("Address: " + user.getAddress());
    }

    public static User updateProfile(User user) {
        System.out.println("\n===== UPDATE PROFILE =====");
        System.out.println("1. Update Name");
        System.out.println("2. Update Phone");
        System.out.println("3. Update Address");
        System.out.print("Enter choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine();
        String query = "";
        String newValue = "";
        switch (choice) {
            case 1:
                System.out.print("New Name: ");
                newValue = scanner.nextLine();
                query = "UPDATE users SET name = ? WHERE id = ?";
                user.setName(newValue);
                break;
            case 2:
                System.out.print("New Phone: ");
                newValue = scanner.nextLine();
                query = "UPDATE users SET phone = ? WHERE id = ?";
                user.setPhone(newValue);
                break;
            case 3:
                System.out.print("New Address: ");
                newValue = scanner.nextLine();
                query = "UPDATE users SET address = ? WHERE id = ?";
                user.setAddress(newValue);
                break;
            default:
                System.out.println("Invalid choice.");
                return user;
        }
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, newValue);
            pstmt.setInt(2, user.getId());
            pstmt.executeUpdate();
            System.out.println("Profile updated successfully!");
        } catch (SQLException e) {
            System.err.println("Update profile error: " + e.getMessage());
        }
        return user;
    }

    public static void changePassword(User user) {
        System.out.println("\n===== CHANGE PASSWORD =====");
        System.out.print("Enter current password: ");
        String currentPassword = scanner.nextLine();
        // Verify current password
        String verifyQuery = "SELECT password FROM users WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(verifyQuery)) {
            pstmt.setInt(1, user.getId());
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                String dbPassword = rs.getString("password");
                if (!dbPassword.equals(currentPassword)) {
                    System.out.println("Current password is incorrect.");
                    return;
                }
            }
        } catch (SQLException e) {
            System.err.println("Verify password error: " + e.getMessage());
            return;
        }
        System.out.print("Enter new password: ");
        String newPassword = scanner.nextLine();
        System.out.print("Confirm new password: ");
        String confirmPassword = scanner.nextLine();
        if (!newPassword.equals(confirmPassword)) {
            System.out.println("Passwords do not match.");
            return;
        }
        String updateQuery = "UPDATE users SET password = ? WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(updateQuery)) {
            pstmt.setString(1, newPassword);
            pstmt.setInt(2, user.getId());
            pstmt.executeUpdate();
            System.out.println("Password changed successfully!");
        } catch (SQLException e) {
            System.err.println("Change password error: " + e.getMessage());
        }
    }
}