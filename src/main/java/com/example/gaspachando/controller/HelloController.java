package com.example.gaspachando.controller;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class HelloController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }

    @FXML
    private void onIngresar() {}
    @FXML
    private void onDespacho() {}
    @FXML
    private void onReingreso() {}
    @FXML
    private void onEntregado() {}
}
