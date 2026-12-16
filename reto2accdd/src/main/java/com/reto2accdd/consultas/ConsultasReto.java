package com.reto2accdd.consultas;

import com.reto2accdd.config.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ConsultasReto {

    // Recupera y muestra todos los productos de la tabla.
    public void listarTodos() {
        String sql = "SELECT id, referencia, nombre, precio, stock FROM productos ORDER BY id";

        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean hayResultados = false;
            
            while (rs.next()) {
                hayResultados = true;
                System.out.printf("%d | %s | %s | %.2f € | Stock: %d%n",
                        rs.getInt("id"),
                        rs.getString("referencia"),
                        rs.getString("nombre"),
                        rs.getBigDecimal("precio"),
                        rs.getInt("stock"));
            }
            if (!hayResultados) {
                System.out.println("No hay productos registrados.");
            }
        } catch (SQLException e) {
            System.err.println("Error al listar productos: " + e.getMessage());
        }
    }

    // Busca un producto por su identificador usando PreparedStatement.
    public void buscarPorId(int id) {
        String sql = "SELECT id, referencia, nombre, descripcion, precio, stock FROM productos WHERE id = ?";

        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.printf("%d | %s | %s | %s | %.2f € | Stock: %d%n",
                            rs.getInt("id"),
                            rs.getString("referencia"),
                            rs.getString("nombre"),
                            rs.getString("descripcion"),
                            rs.getBigDecimal("precio"),
                            rs.getInt("stock"));
                } else {
                    System.out.println("No se encontró ningún producto con ID " + id + ".");
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar producto por ID: " + e.getMessage());
        }
    }

    // Busca productos cuyo nombre contenga el texto indicado.
    public void buscarPorNombre(String texto) {
        String sql = "SELECT id, referencia, nombre, precio, stock FROM productos WHERE nombre LIKE ? ORDER BY nombre";

        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + texto + "%");

            try (ResultSet rs = ps.executeQuery()) {
                boolean hayResultados = false;
                while (rs.next()) {
                    hayResultados = true;
                    System.out.printf("%d | %s | %s | %.2f € | Stock: %d%n",
                            rs.getInt("id"),
                            rs.getString("referencia"),
                            rs.getString("nombre"),
                            rs.getBigDecimal("precio"),
                            rs.getInt("stock"));
                }
                if (!hayResultados) {
                    System.out.println("No se encontraron productos que coincidan con \"" + texto + "\".");
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar productos por nombre: " + e.getMessage());
        }
    }
}
