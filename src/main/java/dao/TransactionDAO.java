package dao;

import database_connection.DBConnection;
import model.Transaction;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAO {

    // ================= GET TRANSACTIONS =================
    public List<Transaction> getTransactionsByUserId(int userId) {

        List<Transaction> list = new ArrayList<>();

        String sql =
                "SELECT t.transaction_id, t.dateT, t.amount, t.note, " +
                        "c.type AS category_type " +
                        "FROM transactions t " +
                        "LEFT JOIN category c ON t.category_id = c.category_id " +
                        "WHERE t.user_id = ? " +
                        "ORDER BY t.dateT DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Transaction tr = new Transaction();

                tr.setTransactionId(rs.getInt("transaction_id"));

                Date dbDate = rs.getDate("dateT");
                if (dbDate != null) {
                    tr.setDate(dbDate.toLocalDate());
                }

                tr.setAmount(rs.getDouble("amount"));
                tr.setNote(rs.getString("note"));
                tr.setCategoryType(rs.getString("category_type"));

                list.add(tr);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ================= INSERT =================
    public boolean insertTransaction(Transaction t) {

        String sql =
                "INSERT INTO transactions (user_id, category_id, dateT, amount, note) " +
                        "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, t.getUserId());
            ps.setInt(2, t.getCategoryId());
            ps.setDate(3, Date.valueOf(t.getDate()));
            ps.setDouble(4, t.getAmount());
            ps.setString(5, t.getNote());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ================= DELETE =================
    public boolean deleteTransaction(int transactionId) {

        String sql = "DELETE FROM transactions WHERE transaction_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, transactionId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ================= UPDATE =================
    public boolean updateTransaction(Transaction t) {

        String sql =
                "UPDATE transactions SET dateT=?, amount=?, note=?, category_id=? " +
                        "WHERE transaction_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, Date.valueOf(t.getDate()));
            ps.setDouble(2, t.getAmount());
            ps.setString(3, t.getNote());
            ps.setInt(4, t.getCategoryId());
            ps.setInt(5, t.getTransactionId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ================= TOTAL INCOME =================
    public double getTotalIncome(int userId) {

        String sql =
                "SELECT COALESCE(SUM(t.amount), 0) AS total " +
                        "FROM transactions t " +
                        "JOIN category c ON t.category_id = c.category_id " +
                        "WHERE t.user_id = ? AND c.type = 'Income'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) return rs.getDouble("total");

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    // ================= TOTAL EXPENSE =================
    public double getTotalExpense(int userId) {

        String sql =
                "SELECT COALESCE(SUM(t.amount), 0) AS total " +
                        "FROM transactions t " +
                        "JOIN category c ON t.category_id = c.category_id " +
                        "WHERE t.user_id = ? AND c.type = 'Expense'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) return rs.getDouble("total");

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
}
