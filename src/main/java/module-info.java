module com.example.gaspachando {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.example.gaspachando to javafx.fxml;
    opens com.example.gaspachando.controller to javafx.fxml;
    opens com.example.gaspachando.model to javafx.base, javafx.fxml;

    exports com.example.gaspachando;
    exports com.example.gaspachando.controller;
    exports com.example.gaspachando.model;
}