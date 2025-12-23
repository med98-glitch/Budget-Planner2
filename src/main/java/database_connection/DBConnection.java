package database_connection;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class
DBConnection {
    private static final String URL = "jdbc:oracle:thin:@10.211.55.3:1521:FREE";
    private static final String USER = "system";
    private static final String PASSWORD = "system";

    static {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
        } catch (ClassNotFoundException e) {
            System.err.println("Oracle JDBC Driver not found: " + e.getMessage());
        }
    }

    public static Connection getConnection() throws SQLException {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            System.err.println("Error connecting to Oracle DB: " + e.getMessage());
            throw e;
        }
    }

    public static void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                System.err.println("Error closing DB connection: " + e.getMessage());
            }
        }
    }

}
