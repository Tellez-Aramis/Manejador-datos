package compraventa;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;

public class TestConnection {
    public static void main(String[] args) {
        Connection conn = null;
        try {
            conn = Conexion.getConnection();
            
            if(conn != null && !conn.isClosed()) {
                System.out.println("¡Conexión exitosa con la base de datos!");
                
                try (Statement stmt = conn.createStatement();
                     ResultSet rs = stmt.executeQuery("SELECT 1")) {
                    if(rs.next()) {
                        System.out.println("Consulta de prueba ejecutada correctamente");
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("\n--- ERROR DE CONEXIÓN ---");
            System.err.println("SQLState: " + e.getSQLState());
            System.err.println("Código de error: " + e.getErrorCode());
            System.err.println("Mensaje: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                    System.out.println("Conexión cerrada correctamente");
                } catch (SQLException e) {
                    System.err.println("Error al cerrar conexión: " + e.getMessage());
                }
            }
        }
    }
}