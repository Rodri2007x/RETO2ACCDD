package com.reto2accdd.config;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public final class ConexionBD {

    private static final Properties PROPS = new Properties();

    // Carga la configuración de conexión desde db.properties.
    static {
        try (InputStream is = ConexionBD.class.getResourceAsStream("/db.properties")) {
            if (is == null) {
                throw new RuntimeException("No se encontró db.properties en resources.");
            }
            PROPS.load(is);
        } catch (Exception e) {
            throw new RuntimeException("Error al cargar db.properties: " + e.getMessage(), e);
        }
    }

    private ConexionBD() {
    }

    // Abre y devuelve una conexión JDBC reutilizando la configuración.
    public static Connection getConexion() throws SQLException {
        try {
            return DriverManager.getConnection(
                    PROPS.getProperty("db.url"),
                    PROPS.getProperty("db.user"),
                    PROPS.getProperty("db.password", ""));
        } catch (SQLException e) {
            System.err.println("Error de conexión con la BD: " + e.getMessage());
            throw e;
        }
    }

    // Cierra de forma segura los recursos JDBC recibidos.
    public static void cerrar(AutoCloseable... recursos) {
        for (int i = 0; i < recursos.length; i++) {
            AutoCloseable r = recursos[i];
            if (r != null) {
                try {
                    r.close();
                } catch (Exception e) {
                    System.err.println("Error al cerrar recurso: " + e.getMessage());
                }
            }
        }
    }
}
