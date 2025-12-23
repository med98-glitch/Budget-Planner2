package controller;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import model.User;
import dao.userDAO;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.*;

import database_connection.DBConnection;

import java.util.ArrayList;

public class LoginController {

    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;

    @FXML
    private void handleLogin() {
        try {
            String email = emailField.getText();
            String pass = passwordField.getText();

            userDAO userDao = new userDAO();
            User user = userDao.findByEmail(email);

            System.out.println(pass);
            System.out.println(email);
            //System.out.println(user.getPassword());

            if (user == null) {
                showAlert(Alert.AlertType.WARNING, "Error", "User not found!");
                System.out.println("User not found!");
                return;
            }


            if (user.getPassword().trim().equals(pass.trim())) {
                System.out.println("Login successful!");
                System.out.println("Logging in user: id=" + user.getUserId() + ", email=" + user.getEmail());


                // Load Dashboard FXML
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/dashboard.fxml"));
                Parent root = loader.load();

                // Get controller and pass user ID
                DashboardController dashboardController = loader.getController();
                dashboardController.setUserId(user.getUserId()); // Pass logged-in user ID

                // Show dashboard in new stage
                Stage stage = new Stage();
                stage.setTitle("Dashboard");
                stage.setScene(new Scene(root));
                stage.show();

                // Close login window
                Stage loginStage = (Stage) emailField.getScene().getWindow();
                loginStage.close();

            } else {
                showAlert(Alert.AlertType.WARNING, "Error", "Incorrect password!");
                System.out.println("Incorrect password!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void handlecancel(ActionEvent actionEvent) {
        emailField.clear();
        passwordField.clear();



    }

    @FXML
    private void handleExit() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Exit");
        alert.setHeaderText(null);
        alert.setContentText("Are you sure you want to exit?");

        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                System.exit(0);
            }
        });
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

}
