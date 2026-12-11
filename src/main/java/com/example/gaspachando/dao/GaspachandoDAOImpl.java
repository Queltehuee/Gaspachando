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
import java.sql.Types;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GaspachandoDAOImpl implements GaspachandoDAO {

    @Override
    public List<Destinatario> obtenerDestinatarios() throws PersistenciaException {
        String sql = "SELECT rut, nombre, ap_paterno, ap_materno, direccion, telefono, numero_paquetes " +
                "FROM destinatario ORDER BY ap_paterno, nombre";

        List<Destinatario> lista = new ArrayList<>();

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearDestinatario(rs));
            }
            return lista;

        } catch (SQLException e) {
            throw new PersistenciaException("No se pudieron obtener los destinatarios desde la base de datos.", e);
        }
    }

    @Override
    public Destinatario buscarDestinatarioPorRut(String rut) throws PersistenciaException {
        String sql = "SELECT rut, nombre, ap_paterno, ap_materno, direccion, telefono, numero_paquetes " +
                "FROM destinatario WHERE rut = ?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, rut == null ? null : rut.trim().toUpperCase());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearDestinatario(rs);
                }
                return null;
            }

        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo buscar el destinatario con RUT " + rut + ".", e);
        }
    }

    @Override
    public void insertarDestinatario(Destinatario destinatario) throws PersistenciaException {
        String sql = "INSERT INTO destinatario " +
                "(rut, nombre, ap_paterno, ap_materno, direccion, telefono, numero_paquetes) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, destinatario.getRut());
            ps.setString(2, destinatario.getNombre());
            ps.setString(3, destinatario.getApPaterno());
            ps.setString(4, destinatario.getApMaterno());
            ps.setString(5, destinatario.getDireccion());
            ps.setString(6, destinatario.getTelefono());
            ps.setInt(7, destinatario.getNumeroPaquetes());
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo registrar el destinatario en la base de datos.", e);
        }
    }

    @Override
    public void actualizarDestinatario(Destinatario destinatario) throws PersistenciaException {
        String sql = "UPDATE destinatario SET " +
                "nombre = ?, ap_paterno = ?, ap_materno = ?, direccion = ?, telefono = ?, numero_paquetes = ? " +
                "WHERE rut = ?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, destinatario.getNombre());
            ps.setString(2, destinatario.getApPaterno());
            ps.setString(3, destinatario.getApMaterno());
            ps.setString(4, destinatario.getDireccion());
            ps.setString(5, destinatario.getTelefono());
            ps.setInt(6, destinatario.getNumeroPaquetes());
            ps.setString(7, destinatario.getRut());

            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new PersistenciaException("No se encontró el destinatario con RUT " + destinatario.getRut() + " para actualizar.");
            }

        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo actualizar el destinatario en la base de datos.", e);
        }
    }

    @Override
    public void eliminarDestinatario(String rut) throws PersistenciaException {
        String sql = "DELETE FROM destinatario WHERE rut = ?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, rut == null ? null : rut.trim().toUpperCase());

            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new PersistenciaException("No se encontró el destinatario con RUT " + rut + " para eliminar.");
            }

        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo eliminar el destinatario de la base de datos.", e);
        }
    }

    @Override
    public List<Paquete> obtenerPaquetes() throws PersistenciaException {
        String sql = "SELECT codigo, peso, cant_elementos, tamano_paquete, tipo_empaquetado, " +
                "fecha_ingreso, fecha_salida, fecha_reingreso, estado, ubicacion, rut_destinatario " +
                "FROM paquete ORDER BY fecha_ingreso DESC, codigo";

        List<Paquete> lista = new ArrayList<>();
        Map<String, Destinatario> cacheDestinatarios = cargarMapaDestinatarios();

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearPaquete(rs, cacheDestinatarios));
            }
            return lista;

        } catch (SQLException e) {
            throw new PersistenciaException("No se pudieron obtener los paquetes desde la base de datos.", e);
        }
    }

    @Override
    public Paquete buscarPaquetePorCodigo(String codigo) throws PersistenciaException {
        String sql = "SELECT codigo, peso, cant_elementos, tamano_paquete, tipo_empaquetado, " +
                "fecha_ingreso, fecha_salida, fecha_reingreso, estado, ubicacion, rut_destinatario " +
                "FROM paquete WHERE codigo = ?";

        Map<String, Destinatario> cacheDestinatarios = cargarMapaDestinatarios();

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, codigo == null ? null : codigo.trim().toUpperCase());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearPaquete(rs, cacheDestinatarios);
                }
                return null;
            }

        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo buscar el paquete con código " + codigo + ".", e);
        }
    }

    @Override
    public void insertarPaquete(Paquete paquete) throws PersistenciaException {
        if (paquete.getDestinatario() == null) {
            throw new PersistenciaException("El paquete debe tener un destinatario asociado.");
        }

        String sql = "INSERT INTO paquete " +
                "(codigo, peso, cant_elementos, tamano_paquete, tipo_empaquetado, " +
                "fecha_ingreso, fecha_salida, fecha_reingreso, estado, ubicacion, rut_destinatario) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            cargarParametrosPaquete(ps, paquete);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo registrar el paquete en la base de datos.", e);
        }
    }

    @Override
    public void actualizarPaquete(Paquete paquete) throws PersistenciaException {
        if (paquete.getDestinatario() == null) {
            throw new PersistenciaException("El paquete debe tener un destinatario asociado.");
        }

        String sql = "UPDATE paquete SET " +
                "peso = ?, cant_elementos = ?, tamano_paquete = ?, tipo_empaquetado = ?, " +
                "fecha_ingreso = ?, fecha_salida = ?, fecha_reingreso = ?, estado = ?, " +
                "ubicacion = ?, rut_destinatario = ? " +
                "WHERE codigo = ?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, paquete.getPeso());
            ps.setInt(2, paquete.getCantElementos());
            ps.setString(3, paquete.getTamanoPaquete());
            ps.setString(4, paquete.getTipoEmpaquetado());
            ps.setDate(5, paquete.getFechaIngreso() != null ? Date.valueOf(paquete.getFechaIngreso()) : null);

            if (paquete.getFechaSalida() != null) {
                ps.setDate(6, Date.valueOf(paquete.getFechaSalida()));
            } else {
                ps.setNull(6, Types.DATE);
            }

            if (paquete.getFechaReingreso() != null) {
                ps.setDate(7, Date.valueOf(paquete.getFechaReingreso()));
            } else {
                ps.setNull(7, Types.DATE);
            }

            ps.setString(8, paquete.getEstado());
            ps.setString(9, paquete.getUbicacion());
            ps.setString(10, paquete.getDestinatario().getRut());
            ps.setString(11, paquete.getCodigo());

            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new PersistenciaException("No se encontró el paquete con código " + paquete.getCodigo() + " para actualizar.");
            }

        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo actualizar el paquete en la base de datos.", e);
        }
    }

    @Override
    public void eliminarPaquete(String codigo) throws PersistenciaException {
        String sql = "DELETE FROM paquete WHERE codigo = ?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, codigo == null ? null : codigo.trim().toUpperCase());

            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new PersistenciaException("No se encontró el paquete con código " + codigo + " para eliminar.");
            }

        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo eliminar el paquete de la base de datos.", e);
        }
    }

    private Map<String, Destinatario> cargarMapaDestinatarios() throws PersistenciaException {
        Map<String, Destinatario> mapa = new HashMap<>();
        for (Destinatario d : obtenerDestinatarios()) {
            mapa.put(d.getRut().toUpperCase(), d);
        }
        return mapa;
    }

    private void cargarParametrosPaquete(PreparedStatement ps, Paquete paquete) throws SQLException {
        ps.setString(1, paquete.getCodigo());
        ps.setDouble(2, paquete.getPeso());
        ps.setInt(3, paquete.getCantElementos());
        ps.setString(4, paquete.getTamanoPaquete());
        ps.setString(5, paquete.getTipoEmpaquetado());
        ps.setDate(6, paquete.getFechaIngreso() != null ? Date.valueOf(paquete.getFechaIngreso()) : null);

        if (paquete.getFechaSalida() != null) {
            ps.setDate(7, Date.valueOf(paquete.getFechaSalida()));
        } else {
            ps.setNull(7, Types.DATE);
        }

        if (paquete.getFechaReingreso() != null) {
            ps.setDate(8, Date.valueOf(paquete.getFechaReingreso()));
        } else {
            ps.setNull(8, Types.DATE);
        }

        ps.setString(9, paquete.getEstado());
        ps.setString(10, paquete.getUbicacion());
        ps.setString(11, paquete.getDestinatario().getRut());
    }

    private Destinatario mapearDestinatario(ResultSet rs) throws SQLException {
        Destinatario d = new Destinatario();
        d.setNombre(rs.getString("nombre"));
        d.setApPaterno(rs.getString("ap_paterno"));
        d.setApMaterno(rs.getString("ap_materno"));
        d.setRut(rs.getString("rut"));
        d.setDireccion(rs.getString("direccion"));
        d.setTelefono(rs.getString("telefono"));
        d.setNumeroPaquetes(rs.getInt("numero_paquetes"));
        return d;
    }

    private Paquete mapearPaquete(ResultSet rs, Map<String, Destinatario> cacheDestinatarios) throws SQLException {
        String codigo = rs.getString("codigo");
        double peso = rs.getDouble("peso");
        int cantElementos = rs.getInt("cant_elementos");
        String tamanoPaquete = rs.getString("tamano_paquete");
        String tipoEmpaquetado = rs.getString("tipo_empaquetado");

        Date sqlFechaIngreso = rs.getDate("fecha_ingreso");
        Date sqlFechaSalida = rs.getDate("fecha_salida");
        Date sqlFechaReingreso = rs.getDate("fecha_reingreso");

        LocalDate fechaIngreso = sqlFechaIngreso != null ? sqlFechaIngreso.toLocalDate() : null;
        LocalDate fechaSalida = sqlFechaSalida != null ? sqlFechaSalida.toLocalDate() : null;
        LocalDate fechaReingreso = sqlFechaReingreso != null ? sqlFechaReingreso.toLocalDate() : null;

        String estado = rs.getString("estado");
        String ubicacion = rs.getString("ubicacion");
        String rutDestinatario = rs.getString("rut_destinatario");

        Destinatario destinatario = rutDestinatario != null
                ? cacheDestinatarios.get(rutDestinatario.toUpperCase())
                : null;

        Paquete paquete;
        if ("Fragil".equalsIgnoreCase(tipoEmpaquetado)) {
            paquete = new PaqueteFragil(codigo, peso, cantElementos, tamanoPaquete, fechaIngreso, fechaSalida, fechaReingreso, ubicacion, destinatario);
        } else if ("Quimico".equalsIgnoreCase(tipoEmpaquetado)) {
            paquete = new PaqueteQuimico(codigo, peso, cantElementos, tamanoPaquete, fechaIngreso, fechaSalida, fechaReingreso, ubicacion, destinatario);
        } else {
            paquete = new PaqueteEstandar(codigo, peso, cantElementos, tamanoPaquete, fechaIngreso, fechaSalida, fechaReingreso, ubicacion, destinatario);
        }

        if (estado != null) {
            paquete.setEstado(estado);
        }

        return paquete;
    }
}