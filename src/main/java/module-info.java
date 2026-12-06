module com.example.gaspachando {
    requires javafx.controls;
    requires javafx.fxml;



    opens com.example.gaspachando.controller to javafx.fxml;
    exports com.example.gaspachando;
}