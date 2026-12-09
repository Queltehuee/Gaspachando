package com.example.gaspachando.controller;
import com.example.gaspachando.model.Caja;
import com.example.gaspachando.model.Destinatario;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.time.LocalDate;
import java.time.LocalDateTime;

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

    @FXML private TableView<Caja> tablaPaquete;
    @FXML private TableColumn<Caja,String> colCodigo;
    @FXML private TableColumn<Caja,Double> colPeso;
    @FXML private TableColumn<Caja,String> colTamanoP;
    @FXML private TableColumn<Caja,String> colTipoE;
    @FXML private TableColumn<Caja, LocalDate> colFechaE;
    @FXML private TableColumn<Caja, LocalDate> colFechaS;
    @FXML private TableColumn<Caja, LocalDate> colFechaR;
    @FXML private TableColumn<Caja,Integer> colCostoT;
    @FXML private TableColumn<Caja,String> colEstado;
    @FXML private TableColumn<Caja,String> colUbicacion;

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
