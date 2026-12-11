module com.example.gaspachando {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires java.sql;

    opens com.example.gaspachando.controller to javafx.fxml;
    opens com.example.gaspachando.model to javafx.base;
    exports com.example.gaspachando;
}