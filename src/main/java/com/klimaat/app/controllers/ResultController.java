package com.klimaat.app.controllers;

import com.klimaat.app.Main;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

/**
 * Controller voor het resultaat scherm
 */
public class ResultController {

    @FXML
    private Label co2Label;

    @FXML
    private Label kmLabel;

    @FXML
    private TextArea topsArea;

    @FXML
    private TextArea tipsArea;

    /**
     * Zet de resultaten en genereert tops en tips
     * @param co2 CO2 uitstoot
     * @param km autokilometers equivalent
     * @param isolation isolatie kwaliteit
     * @param windowsOpen ramen open status
     * @param insideTemp binnen temperatuur
     * @param outsideTemp buiten temperatuur
     */
    public void setResults(double co2, double km, String isolation, boolean windowsOpen, 
                           double insideTemp, double outsideTemp) {
        co2Label.setText(String.format("%.2f kg per dag", co2));
        kmLabel.setText(String.format("%.2f kilometer", km));

        generateTops(isolation, windowsOpen, insideTemp, outsideTemp);
        generateTips(isolation, windowsOpen, insideTemp, outsideTemp);
    }

    /**
     * Genereert tops (wat goed gaat)
     * @param isolation isolatie kwaliteit
     * @param windowsOpen ramen open status
     * @param insideTemp binnen temperatuur
     * @param outsideTemp buiten temperatuur
     */
    private void generateTops(String isolation, boolean windowsOpen, double insideTemp, double outsideTemp) {
        StringBuilder tops = new StringBuilder();

        if (isolation.equalsIgnoreCase("Goed")) {
            tops.append("✓ Uitstekende isolatie! Dit bespaart veel energie.\n");
        }

        if (!windowsOpen) {
            tops.append("✓ Ramen zijn dicht, dit voorkomt warmteverlies.\n");
        }

        double tempDiff = insideTemp - outsideTemp;
        if (tempDiff <= 3) {
            tops.append("✓ Klein temperatuurverschil, efficiënt verwarmen!\n");
        }

        if (insideTemp <= 20) {
            tops.append("✓ Binnentemperatuur is energiezuinig ingesteld.\n");
        }

        if (tops.length() == 0) {
            tops.append("Blijf werken aan verbetering van je energieverbruik!");
        }

        topsArea.setText(tops.toString());
    }

    /**
     * Genereert tips (verbeterpunten)
     * @param isolation isolatie kwaliteit
     * @param windowsOpen ramen open status
     * @param insideTemp binnen temperatuur
     * @param outsideTemp buiten temperatuur
     */
    private void generateTips(String isolation, boolean windowsOpen, double insideTemp, double outsideTemp) {
        StringBuilder tips = new StringBuilder();

        if (insideTemp > 21) {
            tips.append("• Zet de verwarming één graad lager (van ")
                .append(String.format("%.1f", insideTemp))
                .append("°C naar ")
                .append(String.format("%.1f", insideTemp - 1))
                .append("°C)\n");
        }

        if (windowsOpen) {
            tips.append("• Sluit de ramen om warmteverlies te voorkomen\n");
        }

        if (isolation.equalsIgnoreCase("Slecht")) {
            tips.append("• Isolatie is laag → overweeg betere isolatie\n");
            tips.append("• Denk aan spouwmuurisolatie of dakisolatie\n");
        } else if (isolation.equalsIgnoreCase("Gemiddeld")) {
            tips.append("• Isolatie kan verbeterd worden voor meer besparing\n");
        }

        double tempDiff = insideTemp - outsideTemp;
        if (tempDiff > 10) {
            tips.append("• Groot temperatuurverschil: overweeg programmeerbare thermostaat\n");
        }

        if (tips.length() == 0) {
            tips.append("Je doet het al goed! Blijf zo doorgaan.");
        }

        tipsArea.setText(tips.toString());
    }

    /**
     * Gaat terug naar home scherm
     */
    @FXML
    private void handleBackToHome() {
        try {
            FXMLLoader loader = new FXMLLoader(Main.class.getResource("home.fxml"));
            Scene scene = new Scene(loader.load(), 600, 600);
            scene.getStylesheets().add(Main.class.getResource("style.css").toExternalForm());
            Stage stage = (Stage) co2Label.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Klimaat-Thuis - Home");
        } catch (Exception e) {
            e.printStackTrace();
        }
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
            Stage stage = (Stage) co2Label.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Klimaat-Thuis");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
