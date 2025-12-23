package controller;

import dao.TransactionDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.chart.PieChart;

public class StatisticsController {

    @FXML
    private PieChart pieChart;

    private int userId;

    public void setUserId(int userId) {
        this.userId = userId;
        loadStatistics();
    }

    private void loadStatistics() {

        TransactionDAO dao = new TransactionDAO();

        double income = dao.getTotalIncome(userId);
        double expense = dao.getTotalExpense(userId);
        double currentBalance =  income - expense;

        ObservableList<PieChart.Data> data =
                FXCollections.observableArrayList(
                        new PieChart.Data("Income", income),
                        new PieChart.Data("Expense", expense),
                        new PieChart.Data("CurrentBalance", currentBalance)
                );

        pieChart.setData(data);
        pieChart.setTitle("Income vs Expense");

        // Apply colors AFTER data is set
        pieChart.applyCss();
        pieChart.layout();

        data.get(0).getNode().setStyle("-fx-pie-color: #1e90ff;");
        data.get(1).getNode().setStyle("-fx-pie-color: #e74c3c;");
        data.get(2).getNode().setStyle("-fx-pie-color: #2ecc71;");
    }
}
