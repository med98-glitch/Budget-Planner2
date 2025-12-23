package database_connection;

import java.sql.Connection;
import java.sql.SQLException;
public class TestDb {



    public static void main(String[] args) {
        try (Connection conn = DBConnection.getConnection()) {
            if (conn != null) {
                System.out.println("✅ Connection successful!");
            } else {
                System.out.println("❌ Connection failed.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


}
