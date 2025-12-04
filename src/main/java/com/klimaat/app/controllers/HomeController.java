package com.klimaat.app.controllers;

import com.klimaat.app.Main;
import com.klimaat.app.models.CO2Calculator;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.stage.Stage;

/**
 * Controller voor het home scherm (klimaatgegevens invoeren)
 */
public class HomeController {

    @FXML
    private ComboBox<String> isolationComboBox;

    @FXML
    private RadioButton windowsOpenRadio;

    @FXML
    private RadioButton windowsClosedRadio;

    @FXML
    private TextField insideTempField;

    @FXML
    private TextField outsideTempField;

    @FXML
    private ToggleGroup windowsGroup;

    /**
     * Initialiseert de controller
     */
    @FXML
    private void initialize() {
        isolationComboBox.getItems().addAll("Goed", "Gemiddeld", "Slecht");
        isolationComboBox.setValue("Gemiddeld");
        
        windowsGroup = new ToggleGroup();
        windowsOpenRadio.setToggleGroup(windowsGroup);
        windowsClosedRadio.setToggleGroup(windowsGroup);
        windowsClosedRadio.setSelected(true);
    }

    /**
     * Handelt de bereken actie af
     */
    @FXML
    private void handleCalculate() {
        String isolation = isolationComboBox.getValue();
        boolean windowsOpen = windowsOpenRadio.isSelected();
        
        String insideTempStr = insideTempField.getText().trim();
        String outsideTempStr = outsideTempField.getText().trim();

        if (insideTempStr.isEmpty() || outsideTempStr.isEmpty()) {
            showAlert("Fout", "Vul alle temperaturen in", Alert.AlertType.ERROR);
            return;
        }

        try {
            double insideTemp = Double.parseDouble(insideTempStr);
            double outsideTemp = Double.parseDouble(outsideTempStr);

            if (insideTemp < -50 || insideTemp > 50) {
                showAlert("Fout", "Binnentemperatuur moet tussen -50 en 50 graden zijn", Alert.AlertType.ERROR);
                return;
            }

            if (outsideTemp < -50 || outsideTemp > 50) {
                showAlert("Fout", "Buitentemperatuur moet tussen -50 en 50 graden zijn", Alert.AlertType.ERROR);
                return;
            }

            CO2Calculator calculator = new CO2Calculator(insideTemp, outsideTemp, isolation, windowsOpen);
            double co2 = calculator.calculateCO2();
            double km = calculator.convertToKm(co2);

            loadResultScreen(co2, km, isolation, windowsOpen, insideTemp, outsideTemp);

        } catch (NumberFormatException e) {
            showAlert("Fout", "Voer geldige getallen in voor temperatuur", Alert.AlertType.ERROR);
        }
    }

    /**
     * Laadt het resultaat scherm met berekende waarden
     * @param co2 CO2 uitstoot
     * @param km autokilometers equivalent
     * @param isolation isolatie kwaliteit
     * @param windowsOpen ramen open status
     * @param insideTemp binnen temperatuur
     * @param outsideTemp buiten temperatuur
     */
    private void loadResultScreen(double co2, double km, String isolation, boolean windowsOpen, 
                                   double insideTemp, double outsideTemp) {
        try {
            FXMLLoader loader = new FXMLLoader(Main.class.getResource("result.fxml"));
            Scene scene = new Scene(loader.load(), 600, 700);
            scene.getStylesheets().add(Main.class.getResource("style.css").toExternalForm());
            
            ResultController controller = loader.getController();
            controller.setResults(co2, km, isolation, windowsOpen, insideTemp, outsideTemp);
            
            Stage stage = (Stage) insideTempField.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Klimaat-Thuis - Resultaat");
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Fout", "Kan resultaat scherm niet laden", Alert.AlertType.ERROR);
        }
    }

    /**
     * Placeholder methode voor externe temperatuur sensor (Arduino/Microbit)
     * @return externe temperatuur
     */
    private double getExternalTemperature() {
        // TODO: Implementeer Arduino/Microbit sensor integratie
        return 0.0;
    }

    /**
     * Handelt uitloggen actie af
     */
    @FXML
    private void handleLogout() {
        try {
            FXMLLoader loader = new FXMLLoader(Main.class.getResource("login.fxml"));
            Scene scene = new Scene(loader.load(), 400, 500);
            scene.getStylesheets().add(Main.class.getResource("style.css").toExternalForm());
            Stage stage = (Stage) insideTempField.getScene().getWindow();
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
