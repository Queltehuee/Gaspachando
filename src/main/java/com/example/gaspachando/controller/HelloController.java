package com.example.gaspachando.controller;

import com.example.gaspachando.dao.DaoImpl;
import com.example.gaspachando.dao.IDao;
import com.example.gaspachando.model.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;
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
    @FXML private Label lblMensajePaquete;
    @FXML private Label lblMensajeBodega;

    @FXML private TableView<Paquete> tablaPaquete;
    @FXML private TableColumn<Paquete, String> colCodigo;
    @FXML private TableColumn<Paquete, Double> colPeso;
    @FXML private TableColumn<Paquete, String> colTamanoP;
    @FXML private TableColumn<Paquete, String> colTipoE;
    @FXML private TableColumn<Paquete, LocalDate> colFechaE;
    @FXML private TableColumn<Paquete, LocalDate> colFechaS;
    @FXML private TableColumn<Paquete, LocalDate> colFechaR;
    @FXML private TableColumn<Paquete, Integer> colCostoT;
    @FXML private TableColumn<Paquete, String> colEstado;
    @FXML private TableColumn<Paquete, String> colUbicacion;

    @FXML private TableView<Destinatario> tablaDestinatario;
    @FXML private TableColumn<Destinatario, String> colRut;
    @FXML private TableColumn<Destinatario, String> colNombreCom;
    @FXML private TableColumn<Destinatario, String> colDireccion;
    @FXML private TableColumn<Destinatario, String> colTelefono;
    @FXML private TableColumn<Destinatario, Integer> colNumeroP;

    private final ObservableList<Paquete> listaPaquetes = FXCollections.observableArrayList();
    private final ObservableList<Destinatario> listaDestinatarios = FXCollections.observableArrayList();
    private final IDao dao = new DaoImpl();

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

        tablaPaquete.setItems(listaPaquetes);
        tablaDestinatario.setItems(listaDestinatarios);

        cargarDatosDesdeBD();
    }

    private void cargarDatosDesdeBD() {
        try {
            listaPaquetes.setAll(dao.listarPaquetes());
            listaDestinatarios.setAll(dao.listarDestinatarios());
        } catch (SQLException e) {
            lblMensajePaquete.setText("Error al conectar con MySQL (XAMPP): " + e.getMessage());
        }
    }

    @FXML
    private void onIngresar() {
        try {
            String codigo = txtCodigo.getText();
            double peso = Double.parseDouble(txtPeso.getText());
            int cantidadElementos = Integer.parseInt(cantElementos.getText());
            String ubicacion = txtUbicacion.getText();
            LocalDate fechaIngreso = dateFecha.getValue();
            String tamano = cbPaquete.getValue();
            String empaquetado = cbEmpaquetado.getValue();
            String nombre = txtNombre.getText();
            String apellidoPaterno = txtApPaterno.getText();
            String apellidoMaterno = txtApMaterno.getText();
            String rut = txtRut.getText();
            String direccion = txtDireccion.getText();
            String telefono = txtTelefono.getText();

            if (codigo == null || codigo.isBlank()) {
                throw new IllegalArgumentException("Debe ingresar el código del paquete");
            }
            if (dao.existeCodigoPaquete(codigo)) {
                throw new IllegalArgumentException("El código ingresado ya existe en la base de datos");
            }

            Destinatario destinatario = null;
            for (Destinatario d : listaDestinatarios) {
                if (d.getRut().equalsIgnoreCase(rut != null ? rut.trim() : "")) {
                    if (!d.getNombre().equalsIgnoreCase(nombre != null ? nombre.trim() : "")
                            || !d.getApPaterno().equalsIgnoreCase(apellidoPaterno != null ? apellidoPaterno.trim() : "")
                            || !d.getApMaterno().equalsIgnoreCase(apellidoMaterno != null ? apellidoMaterno.trim() : "")) {
                        throw new IllegalArgumentException("El RUT ya está registrado con otro nombre o apellidos");
                    }
                    destinatario = d;
                    break;
                }
            }

            if (destinatario == null) {
                destinatario = new Destinatario(rut, nombre, apellidoPaterno, apellidoMaterno, direccion, telefono, 0);
            } else {
                destinatario.setDireccion(direccion);
                destinatario.setTelefono(telefono);
            }

            Paquete paquete;
            if ("Estandar".equals(empaquetado)) {
                paquete = new PaqueteEstandar(codigo, peso, cantidadElementos, tamano, fechaIngreso, null, null, ubicacion, destinatario);
            } else if ("Fragil".equals(empaquetado)) {
                paquete = new PaqueteFragil(codigo, peso, cantidadElementos, tamano, fechaIngreso, null, null, ubicacion, destinatario);
            } else if ("Quimico".equals(empaquetado)) {
                paquete = new PaqueteQuimico(codigo, peso, cantidadElementos, tamano, fechaIngreso, null, null, ubicacion, destinatario);
            } else {
                throw new IllegalArgumentException("Debe seleccionar un tipo de empaquetado");
            }

            destinatario.sumarPaquete();

            // Guardar en MySQL
            dao.guardarDestinatarioSiNoExiste(destinatario);
            dao.guardarPaquete(paquete);

            // Refrescar tablas desde BD
            cargarDatosDesdeBD();
            lblMensajePaquete.setText("Paquete ingresado y guardado en BD correctamente");

            limpiarFormulario();

        } catch (NumberFormatException e) {
            lblMensajePaquete.setText("El peso y la cantidad de elementos deben ser números válidos");
        } catch (IllegalArgumentException e) {
            lblMensajePaquete.setText(e.getMessage());
        } catch (SQLException e) {
            lblMensajePaquete.setText("Error SQL al guardar: " + e.getMessage());
        }
    }

    private void limpiarFormulario() {
        txtCodigo.clear();
        txtPeso.clear();
        cantElementos.clear();
        txtUbicacion.clear();
        txtNombre.clear();
        txtApPaterno.clear();
        txtApMaterno.clear();
        txtRut.clear();
        txtDireccion.clear();
        txtTelefono.clear();
        cbPaquete.setValue(null);
        cbEmpaquetado.setValue(null);
        dateFecha.setValue(null);
    }

    @FXML
    private void onDespacho() {
        Paquete paquete = tablaPaquete.getSelectionModel().getSelectedItem();
        if (paquete == null) {
            lblMensajeBodega.setText("Debe seleccionar un paquete para despachar");
            return;
        }
        if (!ControlDeEstado.puedeDespachar(paquete.getEstado())) {
            lblMensajeBodega.setText("El paquete solo se puede despachar si está Almacenado");
            return;
        }
        try {
            paquete.salida();
            dao.actualizarEstado(paquete.getCodigo(), paquete.getEstado(), paquete.getFechaSalida(), paquete.getFechaReingreso());
            lblMensajeBodega.setText("Paquete despachado correctamente");
            cargarDatosDesdeBD();
        } catch (SQLException e) {
            lblMensajeBodega.setText("Error SQL al despachar: " + e.getMessage());
        }
    }

    @FXML
    private void onEntregado() {
        Paquete paquete = tablaPaquete.getSelectionModel().getSelectedItem();
        if (paquete == null) {
            lblMensajeBodega.setText("Debe seleccionar un paquete para ser entregado");
            return;
        }
        if (!ControlDeEstado.puedeEntregar(paquete.getEstado())) {
            lblMensajeBodega.setText("El paquete solo se puede entregar si está En despacho");
            return;
        }
        try {
            paquete.entregado();
            dao.actualizarEstado(paquete.getCodigo(), paquete.getEstado(), paquete.getFechaSalida(), paquete.getFechaReingreso());
            lblMensajeBodega.setText("Paquete entregado correctamente");
            cargarDatosDesdeBD();
        } catch (SQLException e) {
            lblMensajeBodega.setText("Error SQL al entregar: " + e.getMessage());
        }
    }

    @FXML
    private void onReingreso() {
        Paquete paquete = tablaPaquete.getSelectionModel().getSelectedItem();
        if (paquete == null) {
            lblMensajeBodega.setText("Debe seleccionar un paquete para reingresar");
            return;
        }
        if (!ControlDeEstado.puedeReingresar(paquete.getEstado())) {
            lblMensajeBodega.setText("El paquete debe haber sido despachado para reingresar");
            return;
        }
        try {
            paquete.reIngreso();
            dao.actualizarEstado(paquete.getCodigo(), paquete.getEstado(), paquete.getFechaSalida(), paquete.getFechaReingreso());
            lblMensajeBodega.setText("Paquete reingresado correctamente");
            cargarDatosDesdeBD();
        } catch (SQLException e) {
            lblMensajeBodega.setText("Error SQL al reingresar: " + e.getMessage());
        }
    }
}