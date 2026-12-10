module com.example.gaspachando {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.example.gaspachando to javafx.fxml;
    opens com.example.gaspachando.model to javafx.base;
    exports com.example.gaspachando;
}