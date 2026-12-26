package com.icet.project.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginPageController {

    @FXML
    private TextField txtUsername;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private Label lblUsernameError;

    @FXML
    private Label lblPasswordError;

    @FXML
    private Label lblErrorBanner;

    @FXML
    void loginOnAction(ActionEvent event) throws IOException {
        lblUsernameError.setVisible(false);
        lblUsernameError.setManaged(false);
        lblPasswordError.setVisible(false);
        lblPasswordError.setManaged(false);
        lblErrorBanner.setVisible(false);
        lblErrorBanner.setManaged(false);

        String username = txtUsername.getText();
        String password = txtPassword.getText();

        if (username.isEmpty()) {
            lblUsernameError.setText("Username is required.");
            lblUsernameError.setVisible(true);
            lblUsernameError.setManaged(true);
            return;
        }

        if (password.isEmpty()) {
            lblPasswordError.setText("Password is required.");
            lblPasswordError.setVisible(true);
            lblPasswordError.setManaged(true);
            return;
        }

        if (username.equals("admin") && password.equals("admin123")) {
            Parent root = FXMLLoader.load(getClass().getResource("/view/dashbord.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Dashboard");
            stage.centerOnScreen();
            stage.show();
        } else {
            lblErrorBanner.setText("Invalid username or password.");
            lblErrorBanner.setVisible(true);
            lblErrorBanner.setManaged(true);
        }
    }

    @FXML
    void clearOnAction(ActionEvent event) {
        txtUsername.clear();
        txtPassword.clear();
        lblUsernameError.setVisible(false);
        lblUsernameError.setManaged(false);
        lblPasswordError.setVisible(false);
        lblPasswordError.setManaged(false);
        lblErrorBanner.setVisible(false);
        lblErrorBanner.setManaged(false);
    }

    @FXML
    void forgotPasswordOnAction(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Forgot Password");
        alert.setHeaderText(null);
        alert.setContentText("Please contact the system administrator to reset your password.");
        alert.showAndWait();
    }
}