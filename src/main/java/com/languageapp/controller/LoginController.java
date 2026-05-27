package com.languageapp.controller;

import com.languageapp.service.AuthService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class LoginController {

    @FXML private TextField nameField;
    @FXML private TextField emailField;
    @FXML private PasswordField tokenField;
    @FXML private Button authButton;
    @FXML private Hyperlink toggleLink;
    @FXML private Label authModeLabel;
    @FXML private Label errorLabel;

    private AuthService authService = new AuthService();
    private boolean isLoginMode = true;

    @FXML
    public void initialize() {
        updateUIForMode();
    }

    @FXML
    public void handleLogin(ActionEvent event) {
        String email = emailField.getText();
        String password = tokenField.getText();
        String name = nameField.getText();

        if (email.isEmpty() || password.isEmpty() || (!isLoginMode && name.isEmpty())) {
            errorLabel.setText("Please fill in all fields.");
            return;
        }

        errorLabel.setText("Processing...");
        
        boolean success;
        if (isLoginMode) {
            success = authService.loginWithEmail(email, password);
            if (success) {
                navigateToDashboard(event);
            } else {
                errorLabel.setText("Login failed. Check your credentials.");
            }
        } else {
            success = authService.registerUser(email, password, name);
            if (success) {
                errorLabel.setText("Registration successful! Please log in.");
                isLoginMode = true;
                updateUIForMode();
            } else {
                errorLabel.setText("Registration failed. User might already exist or password is too weak.");
            }
        }
    }

    @FXML
    public void handleToggleMode(ActionEvent event) {
        isLoginMode = !isLoginMode;
        updateUIForMode();
    }

    private void updateUIForMode() {
        if (isLoginMode) {
            authModeLabel.setText("Sign In to Your Account");
            authButton.setText("Sign In");
            toggleLink.setText("Register");
            nameField.setVisible(false);
            nameField.setManaged(false);
        } else {
            authModeLabel.setText("Create a New Account");
            authButton.setText("Register");
            toggleLink.setText("Sign In");
            nameField.setVisible(true);
            nameField.setManaged(true);
        }
        errorLabel.setText("");
        emailField.clear();
        tokenField.clear();
        nameField.clear();
    }

    private void navigateToDashboard(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/dashboard.fxml"));
            Parent root = loader.load();

            DashboardController controller = loader.getController();
            controller.setAuthService(authService);
            controller.initData();

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root, 1200, 800)); // Updated size for new design
            stage.setTitle("LingoPro - Dashboard");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
            errorLabel.setText("Error loading dashboard.");
        }
    }
}
