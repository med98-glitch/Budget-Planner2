package dao;

import database_connection.DBConnection;
import model.Person;
import model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class userDAO {

    private final Connection conn;

    public userDAO() {
        try {
            this.conn = DBConnection.getConnection();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // Find user by email
    public User findByEmail(String email) {
        String sql = "SELECT * FROM users WHERE email = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, email);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
               String _email =  rs.getString("email");
               String password = rs.getString("password");
               String name = rs.getString("name");
                User user = new User();
                user.setEmail(_email);
                user.setPassword(password);
                user.setName(name);
                System.out.println(_email);

                user.setUserId(rs.getInt("user_id"));


                return user;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null; // no user found
    }





    public  ArrayList<String> findEmails() {
        String sql = "SELECT email FROM users";
        ArrayList<String> list = new ArrayList<>();

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String _email =  rs.getString("email");
                User user = new User();
                  list.add(user.getEmail());
                System.out.println(_email);

                user.setId(rs.getInt("USER_ID"));
            }
            return list;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list; // no user found
    }
}
