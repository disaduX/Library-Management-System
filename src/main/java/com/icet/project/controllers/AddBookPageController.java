package com.icet.project.controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class AddBookPageController implements Initializable {

    public static int totalBooks = 0;

    @FXML
    private TextField txtBookId;

    @FXML
    private TextField txtTitle;

    @FXML
    private TextField txtAuthor;

    @FXML
    private ComboBox<String> cmbCategory;

    @FXML
    private TextField txtYear;

    @FXML
    private TextField txtQuantity;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        ObservableList<String> categories = FXCollections.observableArrayList(
                "History",
                "Sinhala",
                "English",
                "Programming",
                "Biography",
                "Other"
        );
        cmbCategory.setItems(categories);
    }

    @FXML
    void btnSaveBookOnAction(ActionEvent event) {
        String bookId = txtBookId.getText();
        String title = txtTitle.getText();
        String author = txtAuthor.getText();
        String category = cmbCategory.getValue();
        String year = txtYear.getText();
        String quantity = txtQuantity.getText();

        if (bookId.isEmpty() || title.isEmpty() || author.isEmpty() || category == null || year.isEmpty() || quantity.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Missing Details");
            alert.setHeaderText(null);
            alert.setContentText("Please fill all fields before adding the book.");
            alert.showAndWait();
            return;
        }

        totalBooks = totalBooks + 1;

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Book Added");
        alert.setHeaderText(null);
        alert.setContentText("Book added successfully!");
        alert.showAndWait();

        clearAllFields();
    }

    @FXML
    void btnClearOnAction(ActionEvent event) {
        clearAllFields();
    }

    private void clearAllFields() {
        txtBookId.setText("");
        txtTitle.setText("");
        txtAuthor.setText("");
        cmbCategory.getSelectionModel().clearSelection();
        txtYear.setText("");
        txtQuantity.setText("");
    }

    @FXML
    void btnDashboardOnAction(ActionEvent event) {
        openPage(event, "/view/dashbord.fxml", "Dashboard");
    }

    @FXML
    void btnAddMemberOnAction(ActionEvent event) {
        openPage(event, "/view/add_member.fxml", "Add Member");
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