package com.example.gaspachando.dao;

import com.example.gaspachando.model.Destinatario;
import com.example.gaspachando.model.Paquete;
import java.util.List;

public interface GaspachandoDAO {

    // Destinatarios
    List<Destinatario> obtenerDestinatarios() throws PersistenciaException;
    Destinatario buscarDestinatarioPorRut(String rut) throws PersistenciaException;
    void insertarDestinatario(Destinatario destinatario) throws PersistenciaException;
    void actualizarDestinatario(Destinatario destinatario) throws PersistenciaException;
    void eliminarDestinatario(String rut) throws PersistenciaException;

    // Paquetes
    List<Paquete> obtenerPaquetes() throws PersistenciaException;
    Paquete buscarPaquetePorCodigo(String codigo) throws PersistenciaException;
    void insertarPaquete(Paquete paquete) throws PersistenciaException;
    void actualizarPaquete(Paquete paquete) throws PersistenciaException;
    void eliminarPaquete(String codigo) throws PersistenciaException;
}