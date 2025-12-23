package controller;

import dao.CategoryDAO;
import dao.TransactionDAO;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import model.Category;
import model.Transaction;

import java.util.List;

public class UpdateTransactionController {

    @FXML private TextField amountField;
    @FXML private DatePicker dateField;
    @FXML private TextArea noteField;
    @FXML private ComboBox<Category> cmbCategory;

    private Transaction transaction;
    private DashboardController dashboardController;

    // ================= INITIALIZE =================
    @FXML
    private void initialize() {
        // Configure ComboBox to show category type
        cmbCategory.setConverter(new StringConverter<>() {
            @Override
            public String toString(Category c) {
                return c == null ? "" : c.getType();
            }

            @Override
            public Category fromString(String s) {
                return null;
            }
        });

        loadCategories();
    }

    // ================= LOAD CATEGORIES =================
    private void loadCategories() {
        CategoryDAO dao = new CategoryDAO();
        List<Category> categories = dao.getAllCategories();

        cmbCategory.getItems().clear();
        if (categories != null && !categories.isEmpty()) {
            cmbCategory.getItems().addAll(categories);
        }
    }

    // ================= RECEIVE TRANSACTION DATA =================
    public void setTransaction(Transaction t) {
        this.transaction = t;

        if (t == null) return;

        amountField.setText(String.valueOf(t.getAmount()));
        dateField.setValue(t.getDate());
        noteField.setText(t.getNote());

        // Select the correct category in the ComboBox
        for (Category c : cmbCategory.getItems()) {
            if (c.getCategoryid() == t.getCategoryId()) {
                cmbCategory.setValue(c);
                break;
            }
        }
    }

    public void setDashboardController(DashboardController dc) {
        this.dashboardController = dc;
    }

    // ================= SAVE UPDATED TRANSACTION =================
    @FXML
    private void handleSave() {

        // ===== Validate form =====
        if (!validateForm()) return;

        transaction.setAmount(Double.parseDouble(amountField.getText()));
        transaction.setDate(dateField.getValue());
        transaction.setNote(noteField.getText());
        transaction.setCategoryId(cmbCategory.getValue().getCategoryid());

        TransactionDAO dao = new TransactionDAO();
        boolean success = dao.updateTransaction(transaction);

        if (success) {
            showAlert(Alert.AlertType.INFORMATION, "Success", "Transaction updated successfully!");
            if (dashboardController != null) {
                dashboardController.refreshTransactions();
            }
            closeWindow();
        } else {
            showError("Update failed!");
        }
    }

    @FXML
    private void handleCancel() {
        closeWindow();
    }

    // ================= FORM VALIDATION =================
    private boolean validateForm() {
        if (dateField.getValue() == null) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Please select a date.");
            return false;
        }
        if (amountField.getText().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Please enter an amount.");
            return false;
        }
        try {
            Double.parseDouble(amountField.getText());
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Amount must be a number.");
            return false;
        }
        if (cmbCategory.getValue() == null) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Please select a category.");
            return false;
        }
        return true;
    }

    // ================= UTILITY =================
    private void closeWindow() {
        Stage stage = (Stage) amountField.getScene().getWindow();
        stage.close();
    }

    private void showError(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
