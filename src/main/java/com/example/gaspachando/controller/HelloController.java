package com.example.gaspachando.controller;

import com.example.gaspachando.dao.GaspachandoDAO;
import com.example.gaspachando.dao.GaspachandoDAOImpl;
import com.example.gaspachando.dao.PersistenciaException;
import com.example.gaspachando.model.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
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
    private final GaspachandoDAO gaspachandoDAO = new GaspachandoDAOImpl();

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
            listaDestinatarios.setAll(gaspachandoDAO.obtenerDestinatarios());
            listaPaquetes.setAll(gaspachandoDAO.obtenerPaquetes());
        } catch (PersistenciaException e) {
            lblMensajeBodega.setText(e.getMessage());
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

            Destinatario destinatario = null;
            boolean destinatarioExistente = false;

            for (Destinatario d : listaDestinatarios) {
                if (d.getRut().equalsIgnoreCase(rut)) {
                    if (!d.getNombre().equalsIgnoreCase(nombre)
                            || !d.getApPaterno().equalsIgnoreCase(apellidoPaterno)
                            || !d.getApMaterno().equalsIgnoreCase(apellidoMaterno)) {
                        throw new IllegalArgumentException("El rut ya está registrado con otro nombre o apellidos");
                    }
                    destinatario = d;
                    destinatarioExistente = true;
                }
            }

            if (destinatario == null) {
                destinatario = new Destinatario(nombre, apellidoPaterno, apellidoMaterno, rut, direccion, telefono, 0);
            }

            for (Paquete p : listaPaquetes) {
                if (p.getCodigo().equalsIgnoreCase(codigo)) {
                    throw new IllegalArgumentException("El codigo ingresado ya existe");
                }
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

            if (destinatarioExistente) {
                gaspachandoDAO.actualizarDestinatario(destinatario);
            } else {
                gaspachandoDAO.insertarDestinatario(destinatario);
            }

            gaspachandoDAO.insertarPaquete(paquete);

            listaPaquetes.add(paquete);
            if (!listaDestinatarios.contains(destinatario)) {
                listaDestinatarios.add(destinatario);
            }

            tablaDestinatario.refresh();
            lblMensajePaquete.setText("Paquete ingresado correctamente");

            txtCodigo.setText("");
            txtPeso.setText("");
            cantElementos.setText("");
            txtUbicacion.setText("");
            txtNombre.setText("");
            txtApPaterno.setText("");
            txtApMaterno.setText("");
            txtRut.setText("");
            txtDireccion.setText("");
            txtTelefono.setText("");
            cbPaquete.setValue(null);
            cbEmpaquetado.setValue(null);
            dateFecha.setValue(null);

        } catch (NumberFormatException e) {
            lblMensajePaquete.setText("El peso y la cantidad de elementos deben ser números");
        } catch (IllegalArgumentException | PersistenciaException e) {
            lblMensajePaquete.setText(e.getMessage());
        }
    }

    @FXML
    private void onDespacho() {
        Paquete paquete = tablaPaquete.getSelectionModel().getSelectedItem();
        if (paquete == null) {
            lblMensajeBodega.setText("Debe seleccionar un paquete para despachar");
            return;
        }
        if (!paquete.enBodega()) {
            lblMensajeBodega.setText("El paquete solo se puede despachar si esta almacenado");
            return;
        }
        try {
            paquete.salida();
            gaspachandoDAO.actualizarPaquete(paquete);
            lblMensajeBodega.setText("Paquete despachado correctamente");
            tablaPaquete.refresh();
        } catch (PersistenciaException e) {
            lblMensajeBodega.setText(e.getMessage());
        }
    }

    @FXML
    private void onEntregado() {
        Paquete paquete = tablaPaquete.getSelectionModel().getSelectedItem();
        if (paquete == null) {
            lblMensajeBodega.setText("Debe seleccionar un paquete para ser entregado");
            return;
        }
        if (!paquete.getEstado().equalsIgnoreCase("En despacho")) {
            lblMensajeBodega.setText("El paquete solo se puede entregar si esta en despacho");
            return;
        }
        try {
            paquete.entregado();
            Destinatario dest = paquete.getDestinatario();
            if (dest != null) {
                dest.paqueteEntregado();
                gaspachandoDAO.actualizarDestinatario(dest);
            }
            gaspachandoDAO.actualizarPaquete(paquete);
            lblMensajeBodega.setText("Paquete entregado correctamente");
            tablaPaquete.refresh();
            tablaDestinatario.refresh();
        } catch (PersistenciaException e) {
            lblMensajeBodega.setText(e.getMessage());
        }
    }

    @FXML
    private void onReingreso() {
        Paquete paquete = tablaPaquete.getSelectionModel().getSelectedItem();
        if (paquete == null) {
            lblMensajeBodega.setText("Debe seleccionar un paquete para reingresar");
            return;
        }
        if (!paquete.getEstado().equalsIgnoreCase("En despacho")) {
            lblMensajeBodega.setText("El paquete debe haber sido despachado para reingresar");
            return;
        }
        try {
            paquete.reIngreso();
            gaspachandoDAO.actualizarPaquete(paquete);
            lblMensajeBodega.setText("Paquete reingresado correctamente");
            tablaPaquete.refresh();
        } catch (PersistenciaException e) {
            lblMensajeBodega.setText(e.getMessage());
        }
    }
}
