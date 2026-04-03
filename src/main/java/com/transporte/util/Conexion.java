

package com.transporte.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    // Ajusta estos datos según tu configuración de MySQL (XAMPP o Workbench)
    private static final String DATABASE = "db_transporte"; 
    private static final String URL = "jdbc:mysql://localhost:3306/" + DATABASE + "?serverTimezone=UTC&useSSL=false";
    private static final String USER = "root"; // Usuario por defecto de XAMPP
    private static final String PASSWORD = "valentina";
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    public static Connection conectar() {
        Connection conexion = null;
        try {
            Class.forName(DRIVER);
            conexion = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Conexión establecida con la base de datos: " + DATABASE);
        } catch (ClassNotFoundException e) {
            System.err.println("❌ Error: No se encontró el Driver de MySQL: " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("❌ Error de SQL al conectar: " + e.getMessage());
        }
        return conexion;
    }

    // Método para cerrar la conexión de forma segura
    public static void cerrar(Connection cn) {
        try {
            if (cn != null && !cn.isClosed()) {
                cn.close();
            }
        } catch (SQLException e) {
            System.err.println("Error al cerrar conexión: " + e.getMessage());
        }
    }
}
