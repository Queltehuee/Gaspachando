package com.example.gaspachando.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Administra la conexion con la base de datos MySQL "gaspachando".
 * Ajustar USUARIO y PASSWORD segun la instalacion local de MySQL.
 * La base y las tablas se crean ejecutando database/gaspachando.sql
 */
public class ConexionBD {

    private static final String HOST = "localhost";
    private static final String PUERTO = "3306";
    private static final String BASE_DE_DATOS = "gaspachando";
    private static final String USUARIO = "root";
    private static final String PASSWORD = "";

    private static final String URL = "jdbc:mysql://" + HOST + ":" + PUERTO + "/" + BASE_DE_DATOS
            + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=America/Santiago";

    /** Devuelve una conexion nueva. Quien la use debe cerrarla (try-with-resources). */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, PASSWORD);
    }

    /** Verifica que la conexion funcione. */
    public static boolean probarConexion() {
        try (Connection con = getConnection()) {
            return con.isValid(3);
        } catch (SQLException e) {
            return false;
        }
    }
}
