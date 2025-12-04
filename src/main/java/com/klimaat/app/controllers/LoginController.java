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
 * Controller voor het login scherm
 */
public class LoginController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    /**
     * Handelt login actie af
     */
    @FXML
    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText();

        System.out.println("\n=== LOGIN POGING ===");
        System.out.println("Username ingevoerd: '" + username + "' (lengte: " + username.length() + ")");
        System.out.println("Password ingevoerd: '" + password + "' (lengte: " + password.length() + ")");

        if (username.isEmpty() || password.isEmpty()) {
            System.out.println("Login geweigerd: lege velden");
            showAlert("Fout", "Vul alle velden in", Alert.AlertType.ERROR);
            return;
        }

        System.out.println("Validatie starten...");
        if (Database.validateLogin(username, password)) {
            System.out.println("Login succesvol! Laden home scherm...");
            loadScreen("home.fxml", "Klimaat-Thuis - Home", 600, 600);
        } else {
            System.out.println("Login mislukt!");
            showAlert("Fout", "Ongeldige gebruikersnaam of wachtwoord", Alert.AlertType.ERROR);
        }
        System.out.println("===================\n");
    }

    /**
     * Opent het registratie scherm
     */
    @FXML
    private void handleRegister() {
        loadScreen("register.fxml", "Account Aanmaken", 400, 450);
    }

    /**
     * Opent het wachtwoord vergeten scherm
     */
    @FXML
    private void handleForgotPassword() {
        loadScreen("forgotpassword.fxml", "Wachtwoord Vergeten", 400, 400);
    }

    /**
     * Laadt een nieuw scherm
     * @param fxmlFile FXML bestandsnaam
     * @param title venster titel
     * @param width breedte
     * @param height hoogte
     */
    private void loadScreen(String fxmlFile, String title, int width, int height) {
        try {
            FXMLLoader loader = new FXMLLoader(Main.class.getResource(fxmlFile));
            Scene scene = new Scene(loader.load(), width, height);
            scene.getStylesheets().add(Main.class.getResource("style.css").toExternalForm());
            Stage stage = (Stage) usernameField.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle(title);
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Fout", "Kan scherm niet laden", Alert.AlertType.ERROR);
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
