package com.example.gaspachando.dao;

import com.example.gaspachando.model.Destinatario;
import com.example.gaspachando.model.Paquete;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public interface IDao {
    void guardarDestinatarioSiNoExiste(Destinatario destinatario) throws SQLException;
    void guardarPaquete(Paquete paquete) throws SQLException;
    boolean existeCodigoPaquete(String codigo) throws SQLException;
    List<Paquete> listarPaquetes() throws SQLException;
    List<Destinatario> listarDestinatarios() throws SQLException;
    void actualizarEstado(String codigo, String nuevoEstado, LocalDate fechaSalida, LocalDate fechaReingreso) throws SQLException;
}