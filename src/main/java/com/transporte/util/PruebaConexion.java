
package com.transporte.util;

import java.sql.Connection;

public class PruebaConexion {
    public static void main(String[] args) {
        Connection cn = Conexion.conectar();
        if (cn != null) {
            System.out.println("¡TODO LISTO! La conexión funciona.");
            Conexion.cerrar(cn);
        } else {
            System.err.println("Hubo un fallo en la conexión.");
        }
    }
}