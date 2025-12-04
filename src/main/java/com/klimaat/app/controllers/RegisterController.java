package com.klimaat.app.controllers;

import com.klimaat.app.Main;
import com.klimaat.app.models.Database;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 * Controller voor het registratie scherm
 */
public class RegisterController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private PasswordField confirmPasswordField;

    /**
     * Handelt registratie actie af
     */
    @FXML
    private void handleRegister() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText();
        String confirmPassword = confirmPasswordField.getText();

        if (username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            showAlert("Fout", "Vul alle velden in", Alert.AlertType.ERROR);
            return;
        }

        if (!password.equals(confirmPassword)) {
            showAlert("Fout", "Wachtwoorden komen niet overeen", Alert.AlertType.ERROR);
            return;
        }

        if (username.length() < 3) {
            showAlert("Fout", "Gebruikersnaam moet minimaal 3 tekens zijn", Alert.AlertType.ERROR);
            return;
        }

        if (password.length() < 4) {
            showAlert("Fout", "Wachtwoord moet minimaal 4 tekens zijn", Alert.AlertType.ERROR);
            return;
        }

        if (Database.registerUser(username, password)) {
            showAlert("Succes", "Account succesvol aangemaakt!", Alert.AlertType.INFORMATION);
            handleBackToLogin();
        } else {
            showAlert("Fout", "Gebruikersnaam bestaat al", Alert.AlertType.ERROR);
        }
    }

    /**
     * Gaat terug naar login scherm
     */
    @FXML
    private void handleBackToLogin() {
        try {
            FXMLLoader loader = new FXMLLoader(Main.class.getResource("login.fxml"));
            Scene scene = new Scene(loader.load(), 400, 500);
            scene.getStylesheets().add(Main.class.getResource("style.css").toExternalForm());
            Stage stage = (Stage) usernameField.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Klimaat-Thuis");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Toont een alert dialoog
     * @param title titel
     * @param message bericht
     * @param type alert type
     */
    private void showAlert(String title, String message, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
