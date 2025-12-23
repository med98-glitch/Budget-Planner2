package test;

import database_connection.DBConnection;
import java.sql.*;

public class TestTransactions {
    public static void main(String[] args) {
        int userId = 2; // the user you want to test

        // Simple query without join
        String sql = "SELECT transaction_id, user_id, category_id, dateT, amount, note " +
                "FROM transactions " +
                "WHERE user_id = ? " ;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);  // safely set the parameter
            ResultSet rs = ps.executeQuery();

            int count = 0;
            while (rs.next()) {
                count++;
                System.out.println(
                        "ID: " + rs.getInt("transaction_id") +
                                ", UserID: " + rs.getInt("user_id") +
                                ", CategoryID: " + rs.getInt("category_id") +
                                ", Date: " + rs.getDate("dateT") +
                                ", Amount: " + rs.getDouble("amount") +
                                ", Note: " + rs.getString("note")
                );
            }

            System.out.println("Total transactions found: " + count);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
