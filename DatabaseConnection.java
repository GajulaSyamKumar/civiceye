import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URL_POSTGRES = "jdbc:postgresql://localhost:5432/postgres";
    private static final String URL_CIVICEYE = "jdbc:postgresql://localhost:5432/civiceye";
    private static final String USER = "postgres";
    private static final String PASSWORD = "postgres";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("PostgreSQL JDBC Driver not found. Make sure postgresql-42.7.3.jar is in classpath.");
        }
        return DriverManager.getConnection(URL_CIVICEYE, USER, PASSWORD);
    }

    public static void initializeDatabase() {
        // 1. Ensure driver is loaded
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("PostgreSQL JDBC Driver not found. Make sure postgresql-42.7.3.jar is in classpath.");
            return;
        }

        // 2. Connect to postgres database to check/create 'civiceye' database
        try (Connection conn = DriverManager.getConnection(URL_POSTGRES, USER, PASSWORD);
             Statement stmt = conn.createStatement()) {
            
            var rs = stmt.executeQuery("SELECT 1 FROM pg_database WHERE datname='civiceye'");
            if (!rs.next()) {
                stmt.executeUpdate("CREATE DATABASE civiceye");
                System.out.println("Database 'civiceye' created successfully.");
            }
        } catch (SQLException e) {
            // "42P04" state is standard code for duplicate_database in PostgreSQL
            if (!"42P04".equals(e.getSQLState())) {
                System.err.println("Error checking/creating database: " + e.getMessage());
            }
        }

        // 3. Connect to 'civiceye' database to create the required tables
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS incidents (" +
                    "id INT PRIMARY KEY, " +
                    "issue VARCHAR(1000)" +
                    ")");

            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS complaints (" +
                    "id INT PRIMARY KEY, " +
                    "name VARCHAR(255), " +
                    "complaint VARCHAR(1000), " +
                    "status VARCHAR(255)" +
                    ")");

            System.out.println("Database tables initialized successfully.");
        } catch (SQLException e) {
            System.err.println("Error initializing database tables: " + e.getMessage());
        }
    }
}
