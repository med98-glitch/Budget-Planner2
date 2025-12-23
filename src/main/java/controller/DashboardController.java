package controller;

import dao.TransactionDAO;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import javafx.scene.layout.HBox;
import model.Transaction;

import java.util.List;

public class DashboardController {

    @FXML private Label lblIncome;
    @FXML private Label lblExpense;
    @FXML private Label lblBalance;

    @FXML private TableView<Transaction> transactionTable;
    @FXML private TableColumn<Transaction, String> colType;
    @FXML private TableColumn<Transaction, String> colDate;
    @FXML private TableColumn<Transaction, Double> colAmount;
    @FXML private TableColumn<Transaction, String> colNote;
    @FXML private TableColumn<Transaction, Void> colAction;

    private int userId;

    @FXML
    private void initialize() {
        addActionButtonsToTable();
    }

    public void setUserId(int userId) {
        this.userId = userId;
        loadTransactions();
        updateSummaryCards();
    }

    private void loadTransactions() {
        TransactionDAO dao = new TransactionDAO();
        List<Transaction> list = dao.getTransactionsByUserId(userId);

        colType.setCellValueFactory(new PropertyValueFactory<>("categoryType"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colAmount.setCellValueFactory(new PropertyValueFactory<>("amount"));
        colNote.setCellValueFactory(new PropertyValueFactory<>("note"));

        transactionTable.getItems().setAll(list);
    }

    private void updateSummaryCards() {
        TransactionDAO dao = new TransactionDAO();
        double income = dao.getTotalIncome(userId);
        double expense = dao.getTotalExpense(userId);
        double balance = income - expense;

        lblIncome.setText(String.format("$%.2f", income));
        lblExpense.setText(String.format("$%.2f", expense));
        lblBalance.setText(String.format("$%.2f", balance));
    }

    public void refreshTransactions() {
        loadTransactions();
        updateSummaryCards();
    }

    // ================= Delete & Update Buttons =================
    private void addActionButtonsToTable() {
        colAction.setCellFactory(param -> new TableCell<>() {

            private final Button btnDelete = new Button("Delete");
            private final Button btnUpdate = new Button("Update");
            private final HBox pane = new HBox(5, btnUpdate, btnDelete);

            {
                btnDelete.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white;");
                btnUpdate.setStyle("-fx-background-color: #3498db; -fx-text-fill: white;");

                btnDelete.setOnAction(event -> {
                    Transaction t = getTableView().getItems().get(getIndex());
                    confirmDelete(t);
                });

                btnUpdate.setOnAction(event -> {
                    Transaction t = getTableView().getItems().get(getIndex());
                    openUpdateWindow(t);
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) setGraphic(null);
                else setGraphic(pane);
            }
        });
    }

    private void confirmDelete(Transaction t) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION,
                "Are you sure you want to delete this transaction?",
                ButtonType.YES, ButtonType.NO);
        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.YES) {
                TransactionDAO dao = new TransactionDAO();
                if (dao.deleteTransaction(t.getTransactionId())) {
                    transactionTable.getItems().remove(t);
                    updateSummaryCards();
                } else {
                    showError("Failed to delete transaction.");
                }
            }
        });
    }

    private void openUpdateWindow(Transaction t) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/UpdateTransaction.fxml"));
            Parent root = loader.load();

            UpdateTransactionController controller = loader.getController();
            controller.setTransaction(t);
            controller.setDashboardController(this);

            Stage stage = new Stage();
            stage.setTitle("Update Transaction");
            stage.setScene(new Scene(root));
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showError(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    @FXML
    private void openAddTransactionWindow() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/AddTransaction.fxml"));
            Parent root = loader.load();

            AddTransactionController controller = loader.getController();
            controller.setUserId(userId);
            controller.setDashboardController(this);

            Stage stage = new Stage();
            stage.setTitle("Add New Transaction");
            stage.setScene(new Scene(root));
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //open statistic page
    @FXML
    private void openStatistics() {
        try {
            FXMLLoader loader =
                    new FXMLLoader(getClass().getResource("/view/Statistics.fxml"));
            Parent root = loader.load();

            StatisticsController controller = loader.getController();
            controller.setUserId(userId);

            Stage stage = new Stage();
            stage.setTitle("Statistics");
            stage.setScene(new Scene(root));
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
