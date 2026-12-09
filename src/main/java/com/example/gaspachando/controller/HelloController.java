package com.example.gaspachando.controller;
import com.example.gaspachando.model.Paquete;
import com.example.gaspachando.model.Destinatario;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.time.LocalDate;

public class HelloController {

    @FXML private TextField txtCodigo;
    @FXML private TextField txtPeso;
    @FXML private TextField cantElementos;
    @FXML private ComboBox<String> cbPaquete;
    @FXML private ComboBox<String> cbEmpaquetado;
    @FXML private DatePicker dateFecha;
    @FXML private TextField txtUbicacion;
    @FXML private TextField txtNombre;
    @FXML private TextField txtApPaterno;
    @FXML private TextField txtApMaterno;
    @FXML private TextField txtRut;
    @FXML private TextField txtDireccion;
    @FXML private TextField txtTelefono;

    @FXML private TableView<Paquete> tablaPaquete;
    @FXML private TableColumn<Paquete,String> colCodigo;
    @FXML private TableColumn<Paquete,Double> colPeso;
    @FXML private TableColumn<Paquete,String> colTamanoP;
    @FXML private TableColumn<Paquete,String> colTipoE;
    @FXML private TableColumn<Paquete, LocalDate> colFechaE;
    @FXML private TableColumn<Paquete, LocalDate> colFechaS;
    @FXML private TableColumn<Paquete, LocalDate> colFechaR;
    @FXML private TableColumn<Paquete,Integer> colCostoT;
    @FXML private TableColumn<Paquete,String> colEstado;
    @FXML private TableColumn<Paquete,String> colUbicacion;

    @FXML private TableView<Destinatario> tablaDestinatario;
    @FXML private TableColumn<Destinatario,String> colRut;
    @FXML private TableColumn<Destinatario,String> colNombreCom;
    @FXML private TableColumn<Destinatario,String> colDireccion;
    @FXML private TableColumn<Destinatario,String> colTelefono;
    @FXML private TableColumn<Destinatario,Integer> colNumeroP;

    @FXML
    private void initialize() {
        cbPaquete.setItems(FXCollections.observableArrayList("Grande", "Mediano", "Chico"));
        cbEmpaquetado.setItems(FXCollections.observableArrayList("Estandar", "Fragil", "Quimico"));
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colPeso.setCellValueFactory(new PropertyValueFactory<>("peso"));
        colTamanoP.setCellValueFactory(new PropertyValueFactory<>("tamanoPaquete"));
        colTipoE.setCellValueFactory(new PropertyValueFactory<>("tipoEmpaquetado"));
        colFechaE.setCellValueFactory(new PropertyValueFactory<>("fechaIngreso"));
        colFechaS.setCellValueFactory(new PropertyValueFactory<>("fechaSalida"));
        colFechaR.setCellValueFactory(new PropertyValueFactory<>("fechaReingreso"));
        colCostoT.setCellValueFactory(new PropertyValueFactory<>("costoTotal"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colUbicacion.setCellValueFactory(new PropertyValueFactory<>("ubicacion"));

        colRut.setCellValueFactory(new PropertyValueFactory<>("rut"));
        colNombreCom.setCellValueFactory(new PropertyValueFactory<>("nombreCompleto"));
        colDireccion.setCellValueFactory(new PropertyValueFactory<>("direccion"));
        colTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));
        colNumeroP.setCellValueFactory(new PropertyValueFactory<>("numeroPaquetes"));
    }

    @FXML
    private void onIngresar() {

    }
    @FXML
    private void onDespacho() {}
    @FXML
    private void onReingreso() {}
    @FXML
    private void onEntregado() {}
}
