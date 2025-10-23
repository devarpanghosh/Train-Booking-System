
import java.sql.*;

public class AdminServiceGUI {

    public static boolean addTrain(String trainNumber, String trainName, String source,
                                   String destination, String departureTime, String arrivalTime,
                                   int totalSeats, double farePerSeat) {
        String query = "INSERT INTO trains (train_number, train_name, source_station, destination_station, " +
                      "departure_time, arrival_time, total_seats, available_seats, fare_per_seat) " +
                      "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, trainNumber);
            pstmt.setString(2, trainName);
            pstmt.setString(3, source);
            pstmt.setString(4, destination);
            pstmt.setString(5, departureTime);
            pstmt.setString(6, arrivalTime);
            pstmt.setInt(7, totalSeats);
            pstmt.setInt(8, totalSeats);
            pstmt.setDouble(9, farePerSeat);

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean updateTrain(int trainId, String field, String value) {
        String query = "UPDATE trains SET " + field + " = ? WHERE id = ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, value);
            pstmt.setInt(2, trainId);

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean updateTrainSeats(int trainId, int totalSeats) {
        String query = "UPDATE trains SET total_seats = ?, available_seats = ? WHERE id = ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, totalSeats);
            pstmt.setInt(2, totalSeats);
            pstmt.setInt(3, trainId);

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean updateTrainFare(int trainId, double fare) {
        String query = "UPDATE trains SET fare_per_seat = ? WHERE id = ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setDouble(1, fare);
            pstmt.setInt(2, trainId);

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean cancelTrain(int trainId) {
        String query = "UPDATE trains SET status = 'CANCELLED' WHERE id = ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, trainId);

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static void changePassword(String username, String newPassword) {
        String query = "UPDATE admin SET password = ? WHERE username = ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, newPassword);
            pstmt.setString(2, username);

            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
}