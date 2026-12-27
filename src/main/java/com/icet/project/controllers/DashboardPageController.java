package com.icet.project.controllers;

import javafx.animation.FadeTransition;
import javafx.animation.ScaleTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class DashboardPageController implements Initializable {

    @FXML private VBox cardTotalBooks, cardTotalMembers, cardBorrowed, cardOverdue;
    @FXML private Label lblTotalBooks, lblTotalMembers, lblBorrowed, lblOverdue;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        loadDashboardCounts();

        VBox[] cards = {cardTotalBooks, cardTotalMembers, cardBorrowed, cardOverdue};
        for (VBox card : cards) {
            applyCardAnimation(card);
        }
    }

    @FXML
    void btnAddBookOnAction(ActionEvent event) {
        switchScene(event, "/view/add_book.fxml", "Add Book");
    }

    @FXML
    void btnAddMemberOnAction(ActionEvent event) {
        switchScene(event, "/view/add_member.fxml", "Add Member");
    }

    @FXML
    void btnManageMembersOnAction(ActionEvent event) {
        switchScene(event, "/view/manage_member.fxml", "Manage Members");
    }

    @FXML
    void btnIssueBookOnAction(ActionEvent event) {
        switchScene(event, "/view/issue_book.fxml", "Issue Book");
    }

    @FXML
    void btnReturnBookOnAction(ActionEvent event) {
        switchScene(event, "/view/return_book.fxml", "Return Book");
    }

    @FXML
    void btnHistoryOnAction(ActionEvent event) {
        switchScene(event, "/view/borrwing_history.fxml", "Borrowing History");
    }

    @FXML
    void btnLogoutOnAction(ActionEvent event) {
        switchScene(event, "/view/login.fxml", "Login");
    }

    private void loadDashboardCounts() {
        lblTotalBooks.setText(String.valueOf(AddBookPageController.totalBooks));
        lblTotalMembers.setText("0");
        lblBorrowed.setText("0");
        lblOverdue.setText("0");
    }

    private void applyCardAnimation(VBox card) {
        if (card == null) return;

        FadeTransition fade = new FadeTransition(Duration.millis(450), card);
        fade.setFromValue(0.0);
        fade.setToValue(1.0);
        fade.play();

        card.setOnMouseEntered(e -> scaleCard(card, 1.02));
        card.setOnMouseExited(e -> scaleCard(card, 1.0));
    }

    private void scaleCard(VBox card, double scale) {
        ScaleTransition st = new ScaleTransition(Duration.millis(150), card);
        st.setToX(scale);
        st.setToY(scale);
        st.play();
    }

    private void switchScene(ActionEvent event, String fxmlPath, String title) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(fxmlPath));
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