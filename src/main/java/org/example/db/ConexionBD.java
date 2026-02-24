package org.example.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Nos conectamos a la BD speedfast_db con el host asignado por MAMP
public class ConexionBD {

    private static final String URL = "jdbc:mysql://localhost:8889/speedfast_db";
    private static final String USER = "root";
    private static final String PASS = "root";

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    // Método para demostrar try-catch-finally

    public static void probarConexion() {
        Connection conn = null;
        try {
            conn = conectar();
            System.out.println("✅ Conectado a: " + conn.getCatalog());
        } catch (SQLException e) {
            System.out.println("❌ Error de conexión: " + e.getMessage());
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                    System.out.println("🔒 Conexión cerrada");
                } catch (SQLException e) {
                    System.out.println("❌ Error al cerrar: " + e.getMessage());
                }
            }
        }
    }
}