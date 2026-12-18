package com.reto2accdd.consultas;

import com.reto2accdd.config.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ConsultasReto {

    // Recupera todos los productos de la tabla.
    public void listarTodos() {
        String sql = "SELECT id, referencia, nombre, precio, stock FROM productos ORDER BY id";

        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean hayResultados = false;
            while (rs.next()) {
                hayResultados = true;
                System.out.println(rs.getInt("id") + " | "
                        + rs.getString("referencia") + " | "
                        + rs.getString("nombre") + " | "
                        + rs.getBigDecimal("precio") + " € | Stock: "
                        + rs.getInt("stock"));
            }
            if (!hayResultados) {
                System.out.println("No hay productos registrados.");
            }
        } catch (SQLException e) {
            System.err.println("Error al listar productos: " + e.getMessage());
        }
    }

    // Consultas parametrizadas por ID y por nombre usando PreparedStatement.
    public void buscarPorId(int id) {
        String sql = "SELECT id, referencia, nombre, descripcion, precio, stock FROM productos WHERE id = ?";

        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println(rs.getInt("id") + " | "
                            + rs.getString("referencia") + " | "
                            + rs.getString("nombre") + " | "
                            + rs.getString("descripcion") + " | "
                            + rs.getBigDecimal("precio") + " € | Stock: "
                            + rs.getInt("stock"));
                } else {
                    System.out.println("No se encontró ningún producto con ID " + id + ".");
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar producto por ID: " + e.getMessage());
        }
    }

    public void buscarPorNombre(String texto) {
        String sql = "SELECT id, referencia, nombre, precio, stock FROM productos WHERE nombre LIKE ? ORDER BY nombre";

        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + texto + "%");

            try (ResultSet rs = ps.executeQuery()) {
                boolean hayResultados = false;
                while (rs.next()) {
                    hayResultados = true;
                    System.out.println(rs.getInt("id") + " | "
                            + rs.getString("referencia") + " | "
                            + rs.getString("nombre") + " | "
                            + rs.getBigDecimal("precio") + " € | Stock: "
                            + rs.getInt("stock"));
                }
                if (!hayResultados) {
                    System.out.println("No se encontraron productos que coincidan con \"" + texto + "\".");
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar productos por nombre: " + e.getMessage());
        }
    }

    // Recupera productos con su categoría mediante INNER JOIN.
    public void listarProductosConCategoria() {
        String sql = "SELECT p.id, p.referencia, p.nombre, p.precio, c.nombre AS categoria "
                + "FROM productos p "
                + "INNER JOIN categorias c ON p.id_categoria = c.id_categoria "
                + "ORDER BY p.id";

        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean hayResultados = false;
            while (rs.next()) {
                hayResultados = true;
                System.out.println(rs.getInt("id") + " | "
                        + rs.getString("referencia") + " | "
                        + rs.getString("nombre") + " | "
                        + rs.getBigDecimal("precio") + " € | Categoría: "
                        + rs.getString("categoria"));
            }
            if (!hayResultados) {
                System.out.println("No hay productos con categoría registrada.");
            }
        } catch (SQLException e) {
            System.err.println("Error al listar productos con categoría: " + e.getMessage());
        }
    }
}
