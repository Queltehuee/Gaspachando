package com.example.gaspachando.dao;

import com.example.gaspachando.conexion.ConexionBD;
import com.example.gaspachando.model.*;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DaoImpl implements IDao {

    @Override
    public void guardarDestinatarioSiNoExiste(Destinatario d) throws SQLException {
        String sql = """
                INSERT INTO destinatario (rut, nombre, ap_paterno, ap_materno, direccion, telefono)
                VALUES (?, ?, ?, ?, ?, ?)
                ON DUPLICATE KEY UPDATE
                    nombre = VALUES(nombre),
                    ap_paterno = VALUES(ap_paterno),
                    ap_materno = VALUES(ap_materno),
                    direccion = VALUES(direccion),
                    telefono = VALUES(telefono)
                """;
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, d.getRut());
            ps.setString(2, d.getNombre());
            ps.setString(3, d.getApPaterno());
            ps.setString(4, d.getApMaterno());
            ps.setString(5, d.getDireccion());
            ps.setString(6, d.getTelefono());
            ps.executeUpdate();
        }
    }

    @Override
    public boolean existeCodigoPaquete(String codigo) throws SQLException {
        String sql = "SELECT 1 FROM paquete WHERE codigo = ?";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    @Override
    public void guardarPaquete(Paquete p) throws SQLException {
        String sql = """
                INSERT INTO paquete (
                    codigo, peso, cant_elementos, tamano_paquete, tipo_empaquetado,
                    fecha_ingreso, fecha_salida, fecha_reingreso, costo_total,
                    estado, ubicacion, rut_destinatario
                ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getCodigo());
            ps.setDouble(2, p.getPeso());
            ps.setInt(3, p.getCantElementos());
            ps.setString(4, p.getTamanoPaquete());
            ps.setString(5, p.getTipoEmpaquetado());
            ps.setDate(6, Date.valueOf(p.getFechaIngreso()));
            ps.setDate(7, p.getFechaSalida() != null ? Date.valueOf(p.getFechaSalida()) : null);
            ps.setDate(8, p.getFechaReingreso() != null ? Date.valueOf(p.getFechaReingreso()) : null);
            ps.setInt(9, p.getCostoTotal());
            ps.setString(10, p.getEstado());
            ps.setString(11, p.getUbicacion());
            ps.setString(12, p.getDestinatario().getRut());
            ps.executeUpdate();
        }
    }

    @Override
    public List<Paquete> listarPaquetes() throws SQLException {
        List<Paquete> lista = new ArrayList<>();
        String sql = """
                SELECT p.*, d.nombre, d.ap_paterno, d.ap_materno, d.direccion, d.telefono
                FROM paquete p
                INNER JOIN destinatario d ON p.rut_destinatario = d.rut
                ORDER BY p.fecha_ingreso DESC, p.codigo ASC
                """;
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Destinatario dest = new Destinatario(
                        rs.getString("rut_destinatario"),
                        rs.getString("nombre"),
                        rs.getString("ap_paterno"),
                        rs.getString("ap_materno"),
                        rs.getString("direccion"),
                        rs.getString("telefono")
                );

                String codigo = rs.getString("codigo");
                double peso = rs.getDouble("peso");
                int cantElementos = rs.getInt("cant_elementos");
                String tamano = rs.getString("tamano_paquete");
                String tipo = rs.getString("tipo_empaquetado");
                LocalDate fechaIngreso = rs.getDate("fecha_ingreso").toLocalDate();
                Date sqlSalida = rs.getDate("fecha_salida");
                LocalDate fechaSalida = sqlSalida != null ? sqlSalida.toLocalDate() : null;
                Date sqlReingreso = rs.getDate("fecha_reingreso");
                LocalDate fechaReingreso = sqlReingreso != null ? sqlReingreso.toLocalDate() : null;
                int costoTotal = rs.getInt("costo_total");
                String estado = rs.getString("estado");
                String ubicacion = rs.getString("ubicacion");

                Paquete paquete = switch (tipo) {
                    case "Fragil" -> new PaqueteFragil(codigo, peso, cantElementos, tamano,
                            fechaIngreso, fechaSalida, fechaReingreso, costoTotal, estado, ubicacion, dest);
                    case "Quimico" -> new PaqueteQuimico(codigo, peso, cantElementos, tamano,
                            fechaIngreso, fechaSalida, fechaReingreso, costoTotal, estado, ubicacion, dest);
                    default -> new PaqueteEstandar(codigo, peso, cantElementos, tamano,
                            fechaIngreso, fechaSalida, fechaReingreso, costoTotal, estado, ubicacion, dest);
                };
                lista.add(paquete);
            }
        }
        return lista;
    }

    @Override
    public List<Destinatario> listarDestinatarios() throws SQLException {
        List<Destinatario> lista = new ArrayList<>();
        String sql = """
                SELECT d.rut, d.nombre, d.ap_paterno, d.ap_materno, d.direccion, d.telefono,
                       COUNT(p.codigo) AS numero_paquetes
                FROM destinatario d
                LEFT JOIN paquete p ON d.rut = p.rut_destinatario
                GROUP BY d.rut, d.nombre, d.ap_paterno, d.ap_materno, d.direccion, d.telefono
                ORDER BY d.nombre ASC
                """;
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Destinatario(
                        rs.getString("rut"),
                        rs.getString("nombre"),
                        rs.getString("ap_paterno"),
                        rs.getString("ap_materno"),
                        rs.getString("direccion"),
                        rs.getString("telefono"),
                        rs.getInt("numero_paquetes")
                ));
            }
        }
        return lista;
    }

    @Override
    public void actualizarEstado(String codigo, String nuevoEstado, LocalDate fechaSalida, LocalDate fechaReingreso) throws SQLException {
        String sql = "UPDATE paquete SET estado = ?, fecha_salida = ?, fecha_reingreso = ? WHERE codigo = ?";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nuevoEstado);
            ps.setDate(2, fechaSalida != null ? Date.valueOf(fechaSalida) : null);
            ps.setDate(3, fechaReingreso != null ? Date.valueOf(fechaReingreso) : null);
            ps.setString(4, codigo);
            ps.executeUpdate();
        }
    }
}