package controller;

import dao.CategoryDAO;
import dao.TransactionDAO;
import model.Category;
import model.Transaction;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.util.StringConverter;

import java.util.List;

public class AddTransactionController {

    @FXML
    private TextField amountField;

    @FXML
    private DatePicker dateField;

    @FXML
    private TextArea noteField;

    @FXML
    private ComboBox<Category> cmbCategory;

    private int userId;

    /** Inject userId from Dashboard */
    public void setUserId(int userId) {
        this.userId = userId;
        loadCategories();
    }
    private DashboardController dashboardController;

    public void setDashboardController(DashboardController dashboardController) {
        this.dashboardController = dashboardController;
    }
    @FXML
    private void initialize() {
        // Configure ComboBox to show category type
        cmbCategory.setConverter(new StringConverter<Category>() {
            @Override
            public String toString(Category category) {
                return category == null ? "" : category.getType();
            }

            @Override
            public Category fromString(String string) {
                return null;
            }
        });

        // Load categories from DB
        loadCategories();
    }

    private void loadCategories() {
        cmbCategory.getItems().clear();
        CategoryDAO dao = new CategoryDAO();
        List<Category> categories = dao.getAllCategories();
        if (categories != null && !categories.isEmpty()) {
            cmbCategory.getItems().addAll(categories);
        }
    }

    @FXML
    private void handleSave() {
        if (!validateForm()) return;

        Transaction t = new Transaction();
        t.setUserId(userId);
        t.setDate(dateField.getValue());
        t.setAmount(Double.parseDouble(amountField.getText()));
        t.setNote(noteField.getText());
        t.setCategoryId(cmbCategory.getValue().getCategoryid());

        TransactionDAO dao = new TransactionDAO();
        boolean success = dao.insertTransaction(t);

        if (success) {
            showAlert(Alert.AlertType.INFORMATION, "Success", "Transaction added successfully!");
            if (dashboardController != null) {
            dashboardController.refreshTransactions();
            }
            closeWindow();
        } else {
            showAlert(Alert.AlertType.ERROR, "Error", "Failed to save transaction.");
        }
    }

    @FXML
    private void handleCancel() {
        closeWindow();
    }



    private boolean validateForm() {
        if (dateField.getValue() == null) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Select a date.");
            return false;
        }
        if (amountField.getText().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Enter an amount.");
            return false;
        }
        try {
            Double.parseDouble(amountField.getText());
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Amount must be a number.");
            return false;
        }
        if (cmbCategory.getValue() == null) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Select a category.");
            return false;
        }
        return true;
    }

    private void closeWindow() {
        Stage stage = (Stage) dateField.getScene().getWindow();
        stage.close();
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
