module com.example.gaspachando {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.example.gaspachando to javafx.fxml;
    exports com.example.gaspachando;
}