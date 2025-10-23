import java.sql.*;
import java.util.Scanner;

public class TrainService {
    private static final Scanner scanner = new Scanner(System.in);
    
    public static void viewTrainSchedule() {
        System.out.println("\n===== TRAIN SCHEDULE =====");
        
        String query = "SELECT * FROM trains WHERE status = 'ACTIVE' ORDER BY departure_time";
        
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            System.out.println("=".repeat(150));
            System.out.printf("%-5s %-10s %-20s %-20s %-20s %-12s %-12s %-10s %-10s%n",
                    "ID", "Train No", "Train Name", "Source", "Destination", "Dept Time", 
                    "Arr Time", "Avail Seat", "Fare");
            System.out.println("=".repeat(150));
            
            boolean hasTrains = false;
            while (rs.next()) {
                hasTrains = true;
                System.out.printf("%-5d %-10s %-20s %-20s %-20s %-12s %-12s %-10d ₹%-9.2f%n",
                        rs.getInt("id"),
                        rs.getString("train_number"),
                        rs.getString("train_name"),
                        rs.getString("source_station"),
                        rs.getString("destination_station"),
                        rs.getTime("departure_time"),
                        rs.getTime("arrival_time"),
                        rs.getInt("available_seats"),
                        rs.getDouble("fare_per_seat"));
            }
            
            if (!hasTrains) {
                System.out.println("No trains available.");
            }
            
            System.out.println("=".repeat(150));
            
        } catch (SQLException e) {
            System.err.println("Error viewing trains: " + e.getMessage());
        }
    }
    
    public static void searchTrains() {
        System.out.println("\n===== SEARCH TRAINS =====");
        
        System.out.println("Search by:");
        System.out.println("1. Train Number");
        System.out.println("2. Train Name");
        System.out.print("Enter choice: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        
        String query = "";
        String searchValue = "";
        
        switch (choice) {
            case 1:
                System.out.print("Enter Train Number: ");
                searchValue = scanner.nextLine();
                query = "SELECT * FROM trains WHERE train_number LIKE ? AND status = 'ACTIVE'";
                break;
            case 2:
                System.out.print("Enter Train Name: ");
                searchValue = scanner.nextLine();
                query = "SELECT * FROM trains WHERE train_name LIKE ? AND status = 'ACTIVE'";
                break;
            default:
                System.out.println("Invalid choice!");
                return;
        }
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, "%" + searchValue + "%");
            ResultSet rs = pstmt.executeQuery();
            
            System.out.println("\n===== SEARCH RESULTS =====");
            System.out.println("=".repeat(150));
            System.out.printf("%-5s %-10s %-20s %-20s %-20s %-12s %-12s %-10s %-10s%n",
                    "ID", "Train No", "Train Name", "Source", "Destination", "Dept Time", 
                    "Arr Time", "Avail Seat", "Fare");
            System.out.println("=".repeat(150));
            
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.printf("%-5d %-10s %-20s %-20s %-20s %-12s %-12s %-10d ₹%-9.2f%n",
                        rs.getInt("id"),
                        rs.getString("train_number"),
                        rs.getString("train_name"),
                        rs.getString("source_station"),
                        rs.getString("destination_station"),
                        rs.getTime("departure_time"),
                        rs.getTime("arrival_time"),
                        rs.getInt("available_seats"),
                        rs.getDouble("fare_per_seat"));
            }
            
            if (!found) {
                System.out.println("No trains found matching your search.");
            }
            
            System.out.println("=".repeat(150));
            
        } catch (SQLException e) {
            System.err.println("Error searching trains: " + e.getMessage());
        }
    }
    
    public static void checkSeatAvailability() {
        System.out.println("\n===== CHECK SEAT AVAILABILITY =====");
        
        System.out.print("Enter Train Number: ");
        String trainNumber = scanner.nextLine();
        
        String query = "SELECT train_number, train_name, source_station, destination_station, " +
                      "total_seats, available_seats, status FROM trains WHERE train_number = ?";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, trainNumber);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                System.out.println("\n--- Train Details ---");
                System.out.println("Train Number: " + rs.getString("train_number"));
                System.out.println("Train Name: " + rs.getString("train_name"));
                System.out.println("Route: " + rs.getString("source_station") + " → " + rs.getString("destination_station"));
                System.out.println("Total Seats: " + rs.getInt("total_seats"));
                System.out.println("Available Seats: " + rs.getInt("available_seats"));
                System.out.println("Status: " + rs.getString("status"));
                
                int availableSeats = rs.getInt("available_seats");
                if (availableSeats > 0) {
                    System.out.println("\n✓ Seats are AVAILABLE!");
                } else {
                    System.out.println("\n✗ No seats available (WAITLIST)");
                }
            } else {
                System.out.println("Train not found!");
            }
            
        } catch (SQLException e) {
            System.err.println("Error checking seat availability: " + e.getMessage());
        }
    }
    
    public static void trainsBetweenStations() {
        System.out.println("\n===== TRAINS BETWEEN STATIONS =====");
        
        System.out.print("Enter Source Station: ");
        String source = scanner.nextLine();
        
        System.out.print("Enter Destination Station: ");
        String destination = scanner.nextLine();
        
        String query = "SELECT * FROM trains WHERE source_station LIKE ? AND destination_station LIKE ? " +
                      "AND status = 'ACTIVE' ORDER BY departure_time";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, "%" + source + "%");
            pstmt.setString(2, "%" + destination + "%");
            
            ResultSet rs = pstmt.executeQuery();
            
            System.out.println("\n===== AVAILABLE TRAINS =====");
            System.out.println("=".repeat(150));
            System.out.printf("%-5s %-10s %-20s %-20s %-20s %-12s %-12s %-10s %-10s%n",
                    "ID", "Train No", "Train Name", "Source", "Destination", "Dept Time", 
                    "Arr Time", "Avail Seat", "Fare");
            System.out.println("=".repeat(150));
            
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.printf("%-5d %-10s %-20s %-20s %-20s %-12s %-12s %-10d ₹%-9.2f%n",
                        rs.getInt("id"),
                        rs.getString("train_number"),
                        rs.getString("train_name"),
                        rs.getString("source_station"),
                        rs.getString("destination_station"),
                        rs.getTime("departure_time"),
                        rs.getTime("arrival_time"),
                        rs.getInt("available_seats"),
                        rs.getDouble("fare_per_seat"));
            }
            
            if (!found) {
                System.out.println("No trains found between " + source + " and " + destination);
            }
            
            System.out.println("=".repeat(150));
            
        } catch (SQLException e) {
            System.err.println("Error searching trains: " + e.getMessage());
        }
    }
    
    public static Train getTrainById(int trainId) {
        String query = "SELECT * FROM trains WHERE id = ?";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, trainId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new Train(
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
                    rs.getString("status")
                );
            }
            
        } catch (SQLException e) {
            System.err.println("Error fetching train: " + e.getMessage());
        }
        
        return null;
    }
}