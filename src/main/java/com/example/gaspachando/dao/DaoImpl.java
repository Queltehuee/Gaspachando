package com.example.gaspachando.dao;

import com.example.gaspachando.conexion.ConexionBD;
import com.example.gaspachando.model.Destinatario;
import com.example.gaspachando.model.Paquete;
import com.example.gaspachando.model.PaqueteEstandar;
import com.example.gaspachando.model.PaqueteFragil;
import com.example.gaspachando.model.PaqueteQuimico;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DaoImpl implements Dao {

    private static final String SELECT_DESTINATARIO =
            "SELECT rut, nombre, ap_paterno, ap_materno, direccion, telefono, numero_paquetes FROM destinatario";

    private static final String SELECT_PAQUETE =
            "SELECT codigo, peso, cant_elementos, tamano_paquete, tipo_empaquetado, fecha_ingreso, "
                    + "fecha_salida, fecha_reingreso, estado, ubicacion, rut_destinatario FROM paquete";

    // ============================================================
    //  DESTINATARIO
    // ============================================================

    @Override
    public void insertarDestinatario(Destinatario d) throws SQLException {
        String sql = "INSERT INTO destinatario (rut, nombre, ap_paterno, ap_materno, direccion, telefono, numero_paquetes) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, d.getRut());
            ps.setString(2, d.getNombre());
            ps.setString(3, d.getApPaterno());
            ps.setString(4, d.getApMaterno());
            ps.setString(5, d.getDireccion());
            ps.setString(6, d.getTelefono());
            ps.setInt(7, d.getNumeroPaquetes());
            ps.executeUpdate();
        }
    }

    @Override
    public void actualizarDestinatario(Destinatario d) throws SQLException {
        String sql = "UPDATE destinatario SET nombre = ?, ap_paterno = ?, ap_materno = ?, "
                + "direccion = ?, telefono = ?, numero_paquetes = ? WHERE rut = ?";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, d.getNombre());
            ps.setString(2, d.getApPaterno());
            ps.setString(3, d.getApMaterno());
            ps.setString(4, d.getDireccion());
            ps.setString(5, d.getTelefono());
            ps.setInt(6, d.getNumeroPaquetes());
            ps.setString(7, d.getRut());
            ps.executeUpdate();
        }
    }

    @Override
    public Destinatario buscarDestinatarioPorRut(String rut) throws SQLException {
        String sql = SELECT_DESTINATARIO + " WHERE rut = ?";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, rut == null ? null : rut.toUpperCase());
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapearDestinatario(rs) : null;
            }
        }
    }

    @Override
    public List<Destinatario> listarDestinatarios() throws SQLException {
        List<Destinatario> lista = new ArrayList<>();
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT_DESTINATARIO + " ORDER BY ap_paterno, ap_materno, nombre");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapearDestinatario(rs));
            }
        }
        return lista;
    }

    // ============================================================
    //  PAQUETE
    // ============================================================

    @Override
    public void insertarPaquete(Paquete p) throws SQLException {
        String sql = "INSERT INTO paquete (codigo, peso, cant_elementos, tamano_paquete, tipo_empaquetado, "
                + "fecha_ingreso, fecha_salida, fecha_reingreso, estado, ubicacion, rut_destinatario) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getCodigo());
            ps.setDouble(2, p.getPeso());
            ps.setInt(3, p.getCantElementos());
            ps.setString(4, p.getTamanoPaquete());
            ps.setString(5, p.getTipoEmpaquetado());
            ps.setDate(6, aSqlDate(p.getFechaIngreso()));
            ps.setDate(7, aSqlDate(p.getFechaSalida()));
            ps.setDate(8, aSqlDate(p.getFechaReingreso()));
            ps.setString(9, p.getEstado());
            ps.setString(10, p.getUbicacion());
            ps.setString(11, p.getDestinatario().getRut());
            ps.executeUpdate();
        }
    }

    @Override
    public void actualizarPaquete(Paquete p) throws SQLException {
        String sql = "UPDATE paquete SET estado = ?, ubicacion = ?, fecha_salida = ?, fecha_reingreso = ? "
                + "WHERE codigo = ?";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getEstado());
            ps.setString(2, p.getUbicacion());
            ps.setDate(3, aSqlDate(p.getFechaSalida()));
            ps.setDate(4, aSqlDate(p.getFechaReingreso()));
            ps.setString(5, p.getCodigo());
            ps.executeUpdate();
        }
    }

    @Override
    public Paquete buscarPaquetePorCodigo(String codigo) throws SQLException {
        String sql = SELECT_PAQUETE + " WHERE codigo = ?";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, codigo == null ? null : codigo.toUpperCase());
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                Destinatario d = buscarDestinatarioPorRut(rs.getString("rut_destinatario"));
                return mapearPaquete(rs, d);
            }
        }
    }

    @Override
    public boolean existeCodigo(String codigo) throws SQLException {
        String sql = "SELECT 1 FROM paquete WHERE codigo = ?";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, codigo == null ? null : codigo.toUpperCase());
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    @Override
    public List<Paquete> listarPaquetes() throws SQLException {
        return listarPaquetes(SELECT_PAQUETE + " ORDER BY fecha_ingreso, codigo", null);
    }

    @Override
    public List<Paquete> listarPaquetesPorDestinatario(String rut) throws SQLException {
        return listarPaquetes(SELECT_PAQUETE + " WHERE rut_destinatario = ? ORDER BY fecha_ingreso, codigo",
                rut == null ? null : rut.toUpperCase());
    }

    // ============================================================
    //  Auxiliares
    // ============================================================

    /** Lista paquetes compartiendo una unica instancia de Destinatario por rut. */
    private List<Paquete> listarPaquetes(String sql, String rut) throws SQLException {
        Map<String, Destinatario> destinatarios = new HashMap<>();
        for (Destinatario d : listarDestinatarios()) {
            destinatarios.put(d.getRut(), d);
        }

        List<Paquete> lista = new ArrayList<>();
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            if (rut != null) {
                ps.setString(1, rut);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearPaquete(rs, destinatarios.get(rs.getString("rut_destinatario"))));
                }
            }
        }
        return lista;
    }

    private Destinatario mapearDestinatario(ResultSet rs) throws SQLException {
        return new Destinatario(
                rs.getString("nombre"),
                rs.getString("ap_paterno"),
                rs.getString("ap_materno"),
                rs.getString("rut"),
                rs.getString("direccion"),
                rs.getString("telefono"),
                rs.getInt("numero_paquetes"));
    }

    /**
     * Crea la subclase correcta segun tipo_empaquetado. El constructor siempre deja
     * el estado en "Almacenado", por eso el estado guardado se restaura con setEstado.
     */
    private Paquete mapearPaquete(ResultSet rs, Destinatario destinatario) throws SQLException {
        String codigo = rs.getString("codigo");
        double peso = rs.getDouble("peso");
        int cantElementos = rs.getInt("cant_elementos");
        String tamano = rs.getString("tamano_paquete");
        String tipo = rs.getString("tipo_empaquetado");
        LocalDate fechaIngreso = aLocalDate(rs.getDate("fecha_ingreso"));
        LocalDate fechaSalida = aLocalDate(rs.getDate("fecha_salida"));
        LocalDate fechaReingreso = aLocalDate(rs.getDate("fecha_reingreso"));
        String ubicacion = rs.getString("ubicacion");

        Paquete paquete;
        switch (tipo) {
            case "Estandar" -> paquete = new PaqueteEstandar(codigo, peso, cantElementos, tamano,
                    fechaIngreso, fechaSalida, fechaReingreso, ubicacion, destinatario);
            case "Fragil" -> paquete = new PaqueteFragil(codigo, peso, cantElementos, tamano,
                    fechaIngreso, fechaSalida, fechaReingreso, ubicacion, destinatario);
            case "Quimico" -> paquete = new PaqueteQuimico(codigo, peso, cantElementos, tamano,
                    fechaIngreso, fechaSalida, fechaReingreso, ubicacion, destinatario);
            default -> throw new SQLException("Tipo de empaquetado desconocido en la BD: " + tipo);
        }
        paquete.setEstado(rs.getString("estado"));
        return paquete;
    }

    private static Date aSqlDate(LocalDate fecha) {
        return fecha == null ? null : Date.valueOf(fecha);
    }

    private static LocalDate aLocalDate(Date fecha) {
        return fecha == null ? null : fecha.toLocalDate();
    }
}
