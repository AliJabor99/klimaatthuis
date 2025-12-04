package com.klimaat.app;

import com.klimaat.app.models.Database;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

/**
 * Hoofdklasse voor de Klimaat-Thuis applicatie
 */
public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        // Test database connectie bij opstarten
        System.out.println("=== Database Connectie Test ===");
        if (!Database.testConnection()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Database Fout");
            alert.setHeaderText("Kan geen verbinding maken met database");
            alert.setContentText("Controleer of MySQL draait en de database 'klimaat_thuis' bestaat.\n" +
                               "Zie DATABASE_INSTRUCTIES.md voor meer info.");
            alert.showAndWait();
        }
        System.out.println("================================\n");
        
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("login.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 400, 500);
        scene.getStylesheets().add(Main.class.getResource("style.css").toExternalForm());
        stage.setTitle("Klimaat-Thuis");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
