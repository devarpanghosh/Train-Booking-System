import java.sql.*;
import java.util.Scanner;

public class AdminService {
    private static Scanner scanner = new Scanner(System.in);
    
    public static boolean login(String username, String password) {
        String query = "SELECT * FROM admin WHERE username = ? AND password = ?";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            
            ResultSet rs = pstmt.executeQuery();
            return rs.next();
            
        } catch (SQLException e) {
            System.err.println("Login error: " + e.getMessage());
            return false;
        }
    }
    
    public static void addTrain() {
        System.out.println("\n===== ADD NEW TRAIN =====");
        
        System.out.print("Train Number: ");
        String trainNumber = scanner.nextLine();
        
        System.out.print("Train Name: ");
        String trainName = scanner.nextLine();
        
        System.out.print("Source Station: ");
        String sourceStation = scanner.nextLine();
        
        System.out.print("Destination Station: ");
        String destinationStation = scanner.nextLine();
        
        System.out.print("Departure Time (HH:MM:SS): ");
        String departureTime = scanner.nextLine();
        
        System.out.print("Arrival Time (HH:MM:SS): ");
        String arrivalTime = scanner.nextLine();
        
        System.out.print("Total Seats: ");
        int totalSeats = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        System.out.print("Fare Per Seat: ");
        double farePerSeat = scanner.nextDouble();
        scanner.nextLine(); // consume newline
        
        String query = "INSERT INTO trains (train_number, train_name, source_station, destination_station, " +
                      "departure_time, arrival_time, total_seats, available_seats, fare_per_seat) " +
                      "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, trainNumber);
            pstmt.setString(2, trainName);
            pstmt.setString(3, sourceStation);
            pstmt.setString(4, destinationStation);
            pstmt.setString(5, departureTime);
            pstmt.setString(6, arrivalTime);
            pstmt.setInt(7, totalSeats);
            pstmt.setInt(8, totalSeats);
            pstmt.setDouble(9, farePerSeat);
            
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Train added successfully!");
            }
            
        } catch (SQLException e) {
            System.err.println("Error adding train: " + e.getMessage());
        }
    }
    
    public static void updateTrain() {
        System.out.println("\n===== UPDATE TRAIN =====");
        viewAllTrains();
        
        System.out.print("Enter Train ID to update: ");
        int trainId = scanner.nextInt();
        scanner.nextLine();
        
        System.out.println("\nWhat would you like to update?");
        System.out.println("1. Train Name");
        System.out.println("2. Departure Time");
        System.out.println("3. Arrival Time");
        System.out.println("4. Total Seats");
        System.out.println("5. Fare Per Seat");
        System.out.print("Enter choice: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        String query = "";
        String newValue = "";
        
        switch (choice) {
            case 1:
                System.out.print("New Train Name: ");
                newValue = scanner.nextLine();
                query = "UPDATE trains SET train_name = ? WHERE id = ?";
                break;
            case 2:
                System.out.print("New Departure Time (HH:MM:SS): ");
                newValue = scanner.nextLine();
                query = "UPDATE trains SET departure_time = ? WHERE id = ?";
                break;
            case 3:
                System.out.print("New Arrival Time (HH:MM:SS): ");
                newValue = scanner.nextLine();
                query = "UPDATE trains SET arrival_time = ? WHERE id = ?";
                break;
            case 4:
                System.out.print("New Total Seats: ");
                int seats = scanner.nextInt();
                scanner.nextLine();
                query = "UPDATE trains SET total_seats = ?, available_seats = ? WHERE id = ?";
                updateSeats(trainId, seats);
                return;
            case 5:
                System.out.print("New Fare Per Seat: ");
                double fare = scanner.nextDouble();
                scanner.nextLine();
                query = "UPDATE trains SET fare_per_seat = ? WHERE id = ?";
                updateFare(trainId, fare);
                return;
            default:
                System.out.println("Invalid choice!");
                return;
        }
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, newValue);
            pstmt.setInt(2, trainId);
            
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Train updated successfully!");
            } else {
                System.out.println("Train not found!");
            }
            
        } catch (SQLException e) {
            System.err.println("Error updating train: " + e.getMessage());
        }
    }
    
    private static void updateSeats(int trainId, int totalSeats) {
        String query = "UPDATE trains SET total_seats = ?, available_seats = ? WHERE id = ?";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, totalSeats);
            pstmt.setInt(2, totalSeats);
            pstmt.setInt(3, trainId);
            
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Seats updated successfully!");
            }
            
        } catch (SQLException e) {
            System.err.println("Error updating seats: " + e.getMessage());
        }
    }
    
    private static void updateFare(int trainId, double fare) {
        String query = "UPDATE trains SET fare_per_seat = ? WHERE id = ?";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setDouble(1, fare);
            pstmt.setInt(2, trainId);
            
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Fare updated successfully!");
            }
            
        } catch (SQLException e) {
            System.err.println("Error updating fare: " + e.getMessage());
        }
    }
    
    public static void removeTrain() {
        System.out.println("\n===== REMOVE/CANCEL TRAIN =====");
        viewAllTrains();
        
        System.out.print("Enter Train ID to cancel: ");
        int trainId = scanner.nextInt();
        scanner.nextLine();
        
        String query = "UPDATE trains SET status = 'CANCELLED' WHERE id = ?";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, trainId);
            
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Train cancelled successfully!");
            } else {
                System.out.println("Train not found!");
            }
            
        } catch (SQLException e) {
            System.err.println("Error cancelling train: " + e.getMessage());
        }
    }
    
    public static void viewAllTrains() {
        System.out.println("\n===== ALL TRAINS =====");
        
        String query = "SELECT * FROM trains ORDER BY id";
        
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            System.out.println("=".repeat(150));
            System.out.printf("%-5s %-10s %-20s %-20s %-20s %-12s %-12s %-10s %-10s %-10s %-10s%n",
                    "ID", "Train No", "Train Name", "Source", "Destination", "Dept Time", 
                    "Arr Time", "Total Seat", "Avail Seat", "Fare", "Status");
            System.out.println("=".repeat(150));
            
            while (rs.next()) {
                System.out.printf("%-5d %-10s %-20s %-20s %-20s %-12s %-12s %-10d %-10d %-10.2f %-10s%n",
                        rs.getInt("id"),
                        rs.getString("train_number"),
                        rs.getString("train_name"),
                        rs.getString("source_station"),
                        rs.getString("destination_station"),
                        rs.getTime("departure_time"),
                        rs.getTime("arrival_time"),
                        rs.getInt("total_seats"),
                        rs.getInt("available_seats"),
                        rs.getDouble("fare_per_seat"),
                        rs.getString("status"));
            }
            System.out.println("=".repeat(150));
            
        } catch (SQLException e) {
            System.err.println("Error viewing trains: " + e.getMessage());
        }
    }
    
    public static void viewAllBookings() {
        System.out.println("\n===== ALL BOOKINGS =====");
        
        String query = "SELECT b.*, u.name as user_name, u.email, t.train_name, t.train_number " +
                      "FROM bookings b " +
                      "JOIN users u ON b.user_id = u.id " +
                      "JOIN trains t ON b.train_id = t.id " +
                      "ORDER BY b.booking_date DESC";
        
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            System.out.println("=".repeat(160));
            System.out.printf("%-5s %-15s %-25s %-20s %-12s %-12s %-6s %-10s %-10s %-12s %-12s%n",
                    "ID", "PNR", "User", "Train", "Train No", "Journey", "Seats", 
                    "Fare", "Status", "Payment", "Booked On");
            System.out.println("=".repeat(160));
            
            while (rs.next()) {
                System.out.printf("%-5d %-15s %-25s %-20s %-12s %-12s %-6d %-10.2f %-10s %-12s %-12s%n",
                        rs.getInt("id"),
                        rs.getString("pnr_number"),
                        rs.getString("user_name"),
                        rs.getString("train_name"),
                        rs.getString("train_number"),
                        rs.getDate("journey_date"),
                        rs.getInt("num_seats"),
                        rs.getDouble("total_fare"),
                        rs.getString("status"),
                        rs.getString("payment_status"),
                        rs.getDate("booking_date"));
            }
            System.out.println("=".repeat(160));
            
        } catch (SQLException e) {
            System.err.println("Error viewing bookings: " + e.getMessage());
        }
    }
    
    public static void changePassword() {
        System.out.println("\n===== CHANGE PASSWORD =====");
        
        System.out.print("Enter current username: ");
        String username = scanner.nextLine();
        
        System.out.print("Enter current password: ");
        String currentPassword = scanner.nextLine();
        
        if (!login(username, currentPassword)) {
            System.out.println("Invalid credentials!");
            return;
        }
        
        System.out.print("Enter new password: ");
        String newPassword = scanner.nextLine();
        
        String query = "UPDATE admin SET password = ? WHERE username = ?";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, newPassword);
            pstmt.setString(2, username);
            
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Password changed successfully!");
            }
            
        } catch (SQLException e) {
            System.err.println("Error changing password: " + e.getMessage());
        }
    }
}