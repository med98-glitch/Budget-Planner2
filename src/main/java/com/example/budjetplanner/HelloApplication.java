package com.example.budjetplanner;

import database_connection.TestDb;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {

        TestDb.main(null); // to test databse if or

        FXMLLoader loader = new FXMLLoader(
                HelloApplication.class.getResource("/view/login.fxml")
        );
        Scene scene = new Scene(loader.load(), 1000, 700);

        stage.setTitle("Login");
        stage.setScene(scene);
        stage.show();

    }
}
