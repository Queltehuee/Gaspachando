package com.example.gaspachando.dao;

import com.example.gaspachando.model.Destinatario;
import com.example.gaspachando.model.Paquete;

import java.sql.SQLException;
import java.util.List;

public interface Dao {

    void actualizarDestinatario(Destinatario destinatario) throws SQLException;

    Destinatario buscarDestinatarioPorRut(String rut) throws SQLException;

    List<Destinatario> listarDestinatarios() throws SQLException;

    void insertarPaquete(Paquete paquete) throws SQLException;

    void actualizarPaquete(Paquete paquete) throws SQLException;

    Paquete buscarPaquetePorCodigo(String codigo) throws SQLException;

    boolean existeCodigo(String codigo) throws SQLException;

    List<Paquete> listarPaquetes() throws SQLException;

    List<Paquete> listarPaquetesPorDestinatario(String rut) throws SQLException;
}
