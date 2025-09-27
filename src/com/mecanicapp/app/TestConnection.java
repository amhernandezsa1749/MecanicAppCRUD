package com.mecanicapp.app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class TestConnection {
    public static void main(String[] args) {
        // Cambia estos datos según tu configuración
        String url = "jdbc:mysql://localhost:3306/mecanicapp"; 
        String user = "root"; 
        String password = "Invamer2023*"; // si tu root tiene contraseña ponla aquí

        try {
            // Cargar el driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Intentar conexión
            Connection conn = DriverManager.getConnection(url, user, password);

            if (conn != null) {
                System.out.println("✅ Conexión exitosa a la base de datos.");
                conn.close();
            }
        } catch (ClassNotFoundException e) {
            System.out.println("❌ No se encontró el driver de MySQL.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("❌ Error al conectar a la base de datos.");
            e.printStackTrace();
        }
    }
}

