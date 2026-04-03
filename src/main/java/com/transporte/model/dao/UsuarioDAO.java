package com.transporte.model.dao;

import com.transporte.model.entities.Usuario;
import com.transporte.util.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UsuarioDAO {

    public Usuario login(String user, String pass) {
        Usuario usuario = null;
        String sql = "SELECT id, username, rol FROM usuarios WHERE username = ? AND password = ?";
        
        try (Connection cn = Conexion.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setString(1, user);
            ps.setString(2, pass);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                usuario = new Usuario();
                usuario.setId(rs.getInt("id"));
                usuario.setUsername(rs.getString("username"));
                usuario.setRol(rs.getString("rol"));
            }
        } catch (Exception e) {
            System.err.println("Error en login DAO: " + e.getMessage());
        }
        return usuario;
    }
}