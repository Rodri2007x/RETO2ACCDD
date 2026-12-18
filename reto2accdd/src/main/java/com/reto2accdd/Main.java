package com.reto2accdd;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

import com.reto2accdd.config.ConexionBD;
import com.reto2accdd.consultas.ConsultasReto;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        ConsultasReto consultas = new ConsultasReto();
        int opcion = -1;

        System.out.println("=== TIENDA DE RELOJES - PRUEBAS JDBC ===");

        // Comprobar la conexión antes de mostrar el menú.
        try (Connection conn = ConexionBD.getConexion()) {
            System.out.println("Conexión con tienda_relojes correcta.");
        } catch (SQLException e) {
            System.err.println("No se pudo conectar con la base de datos.");
            System.err.println("Comprueba MySQL y el archivo db.properties.");
            System.err.println("Detalle: " + e.getMessage());
            teclado.close();
            return;
        }

        do {
            System.out.println();
            System.out.println("----- MENÚ -----");
            System.out.println("1. Listar todos los relojes");
            System.out.println("2. Buscar reloj por ID");
            System.out.println("3. Buscar reloj por nombre");
            System.out.println("4. Listar relojes con su categoría (JOIN)");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");

            if (teclado.hasNextInt()) {
                opcion = teclado.nextInt();
                teclado.nextLine();

                switch (opcion) {
                    case 1 -> consultas.listarTodos();
                    case 2 -> {
                        System.out.print("Introduce el ID del reloj: ");
                        if (teclado.hasNextInt()) {
                            int id = teclado.nextInt();
                            teclado.nextLine();
                            consultas.buscarPorId(id);
                        } else {
                            System.out.println("El ID debe ser un número entero.");
                            teclado.nextLine();
                        }
                    }
                    case 3 -> {
                        System.out.print("Introduce parte del nombre del reloj: ");
                        String nombre = teclado.nextLine();
                        consultas.buscarPorNombre(nombre);
                    }
                    case 4 -> consultas.listarProductosConCategoria();
                    case 0 -> System.out.println("Saliendo del programa.");
                    default -> System.out.println("Opción no válida. Inténtalo de nuevo.");
                }
            } else {
                System.out.println("Debes introducir un número.");
                teclado.nextLine();
            }
        } while (opcion != 0);

        teclado.close();
    }
}
