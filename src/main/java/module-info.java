module com.klimaat.app {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.klimaat.app to javafx.fxml;
    opens com.klimaat.app.controllers to javafx.fxml;
    
    exports com.klimaat.app;
    exports com.klimaat.app.controllers;
    exports com.klimaat.app.models;
}
