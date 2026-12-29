package com.icet.project.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class AddMemberPageController {

    public static int totalMembers = 0;

    @FXML
    private TextField txtMemberId;

    @FXML
    private TextField txtFullName;

    @FXML
    private TextField txtEmail;

    @FXML
    private TextField txtPhone;

    @FXML
    private TextField txtAddress;

    @FXML
    void btnRegisterMemberOnAction(ActionEvent event) {
        String memberId = txtMemberId.getText();
        String fullName = txtFullName.getText();
        String email = txtEmail.getText();
        String phone = txtPhone.getText();
        String address = txtAddress.getText();

        if (memberId.isEmpty() || fullName.isEmpty() || email.isEmpty() || phone.isEmpty() || address.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Missing Details");
            alert.setHeaderText(null);
            alert.setContentText("Please fill all fields before registering the member.");
            alert.showAndWait();
            return;
        }

        totalMembers = totalMembers + 1;

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Member Registered");
        alert.setHeaderText(null);
        alert.setContentText("Member registered successfully!");
        alert.showAndWait();

        clearAllFields();
    }

    @FXML
    void btnClearOnAction(ActionEvent event) {
        clearAllFields();
    }

    private void clearAllFields() {
        txtMemberId.setText("");
        txtFullName.setText("");
        txtEmail.setText("");
        txtPhone.setText("");
        txtAddress.setText("");
    }

    @FXML
    void btnDashboardOnAction(ActionEvent event) {
        openPage(event, "/view/dashbord.fxml", "Dashboard");
    }

    @FXML
    void btnAddBookOnAction(ActionEvent event) {
        openPage(event, "/view/add_book.fxml", "Add Book");
    }

    @FXML
    void btnManageMembersOnAction(ActionEvent event) {
        openPage(event, "/view/manage_member.fxml", "Manage Members");
    }

    @FXML
    void btnIssueBookOnAction(ActionEvent event) {
        openPage(event, "/view/issue_book.fxml", "Issue Book");
    }

    @FXML
    void btnReturnBookOnAction(ActionEvent event) {
        openPage(event, "/view/return_book.fxml", "Return Book");
    }

    @FXML
    void btnHistoryOnAction(ActionEvent event) {
        openPage(event, "/view/borrwing_history.fxml", "Borrowing History");
    }

    @FXML
    void btnLogoutOnAction(ActionEvent event) {
        openPage(event, "/view/login.fxml", "Login");
    }

    private void openPage(ActionEvent event, String fxmlFile, String title) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(fxmlFile));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle(title);
            stage.centerOnScreen();
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}