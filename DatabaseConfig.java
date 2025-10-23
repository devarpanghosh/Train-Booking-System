import java.sql.*;

public class DatabaseConfig {
    private static final String URL = "jdbc:mysql://localhost:3306/train_booking_db";
    private static final String USER = "root";
    private static final String PASSWORD = "Root@123"; // Change this

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL Driver not found", e);
        }
    }

    public static void initializeDatabase() {
        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/", USER, PASSWORD);
             Statement stmt = conn.createStatement()) {

            // Create database if not exists
            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS train_booking_db");
            System.out.println("Database created/verified successfully");

            // Now create tables and insert admin using proper connection
            createTables();
            insertDefaultAdmin();

        } catch (SQLException e) {
            System.err.println("Database initialization error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void createTables() throws SQLException {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            // Admin table
            String adminTable = "CREATE TABLE IF NOT EXISTS admin (" +
                    "id INT PRIMARY KEY AUTO_INCREMENT," +
                    "username VARCHAR(50) UNIQUE NOT NULL," +
                    "password VARCHAR(100) NOT NULL," +
                    "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                    ")";
            stmt.executeUpdate(adminTable);

            // Users table
            String usersTable = "CREATE TABLE IF NOT EXISTS users (" +
                    "id INT PRIMARY KEY AUTO_INCREMENT," +
                    "name VARCHAR(100) NOT NULL," +
                    "email VARCHAR(100) UNIQUE NOT NULL," +
                    "password VARCHAR(100) NOT NULL," +
                    "phone VARCHAR(15)," +
                    "address VARCHAR(255)," +
                    "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                    ")";
            stmt.executeUpdate(usersTable);

            String trainsTable = "CREATE TABLE IF NOT EXISTS trains (" +
                    "id INT PRIMARY KEY AUTO_INCREMENT," +
                    "train_number VARCHAR(10) UNIQUE NOT NULL," +
                    "train_name VARCHAR(100) NOT NULL," +
                    "source_station VARCHAR(100) NOT NULL," +
                    "destination_station VARCHAR(100) NOT NULL," +
                    "departure_time TIME NOT NULL," +
                    "arrival_time TIME NOT NULL," +
                    "total_seats INT NOT NULL," +
                    "available_seats INT NOT NULL," +
                    "fare_per_seat DOUBLE NOT NULL," +
                    "status ENUM('ACTIVE', 'CANCELLED') DEFAULT 'ACTIVE'," +
                    "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                    ")";
            stmt.executeUpdate(trainsTable);

            // Bookings table
            String bookingsTable = "CREATE TABLE IF NOT EXISTS bookings (" +
                    "id INT PRIMARY KEY AUTO_INCREMENT," +
                    "user_id INT NOT NULL," +
                    "train_id INT NOT NULL," +
                    "booking_date DATE NOT NULL," +
                    "journey_date DATE NOT NULL," +
                    "num_seats INT NOT NULL," +
                    "total_fare DOUBLE NOT NULL," +
                    "status VARCHAR(20) DEFAULT 'CONFIRMED'," +
                    "payment_status VARCHAR(20) DEFAULT 'PENDING'," +
                    "pnr_number VARCHAR(20) UNIQUE NOT NULL," +
                    "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                    "FOREIGN KEY (user_id) REFERENCES users(id)," +
                    "FOREIGN KEY (train_id) REFERENCES trains(id)" +
                    ")";
            stmt.executeUpdate(bookingsTable);
        }
    }

    private static void insertDefaultAdmin() {
        String checkAdmin = "SELECT COUNT(*) FROM admin WHERE username = 'admin'";
        String insertAdmin = "INSERT INTO admin (username, password) VALUES ('admin', 'admin123')";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(checkAdmin)) {
            if (rs.next() && rs.getInt(1) == 0) {
                stmt.executeUpdate(insertAdmin);
                System.out.println("Default admin created: username=admin, password=admin123");
            }
        } catch (SQLException e) {
            System.err.println("Insert default admin error: " + e.getMessage());
        }
    }
} 
