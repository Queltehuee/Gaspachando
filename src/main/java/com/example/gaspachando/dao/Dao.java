package com.example.gaspachando.dao;

import com.example.gaspachando.model.Destinatario;
import com.example.gaspachando.model.Paquete;

import java.sql.SQLException;
import java.util.List;

/**
 * Contrato de acceso a datos del proyecto Gaspachando.
 * La implementacion es {@link DaoImpl}.
 */
public interface Dao {

    // ---------- DESTINATARIO ----------
    void insertarDestinatario(Destinatario destinatario) throws SQLException;

    void actualizarDestinatario(Destinatario destinatario) throws SQLException;

    Destinatario buscarDestinatarioPorRut(String rut) throws SQLException;

    List<Destinatario> listarDestinatarios() throws SQLException;

    // ---------- PAQUETE ----------
    void insertarPaquete(Paquete paquete) throws SQLException;

    /** Actualiza estado, ubicacion y fechas de salida/reingreso del paquete. */
    void actualizarPaquete(Paquete paquete) throws SQLException;

    Paquete buscarPaquetePorCodigo(String codigo) throws SQLException;

    boolean existeCodigo(String codigo) throws SQLException;

    List<Paquete> listarPaquetes() throws SQLException;

    List<Paquete> listarPaquetesPorDestinatario(String rut) throws SQLException;
}
