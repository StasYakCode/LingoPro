package com.languageapp;

import com.languageapp.service.FirebaseService;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Main extends Application {

    private static final Logger logger = LogManager.getLogger(Main.class);

    @Override
    public void start(Stage primaryStage) {
        try {
            FirebaseService.initialize();

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/login.fxml"));
            Parent root = loader.load();
            
            primaryStage.setTitle("Language Learning App - Login");
            primaryStage.setScene(new Scene(root, 600, 400));
            primaryStage.show();
            
            logger.info("Application started successfully.");
        } catch (Exception e) {
            logger.error("Error starting application", e);
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
