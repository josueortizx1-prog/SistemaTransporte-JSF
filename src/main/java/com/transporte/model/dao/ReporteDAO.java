package com.transporte.model.dao;

import com.transporte.model.entities.Mantenimiento;
import com.transporte.util.Conexion;
import java.sql.*;
import java.util.HashMap;
import java.util.Map;

public class ReporteDAO {

    public Map<String, Integer> obtenerConteoPorMarca() {
        Map<String, Integer> datos = new HashMap<>();
        String sql = "SELECT marca, COUNT(*) as total FROM vehiculos WHERE estado = 'Activo' GROUP BY marca";
        
        try (Connection cn = Conexion.conectar();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                datos.put(rs.getString("marca"), rs.getInt("total"));
            }
        } catch (SQLException e) {
            System.err.println("Error en reporte: " + e.getMessage());
        }
        return datos;
    }
    
    
    public Map<String, Double> obtenerGastosCombustible() {
        Map<String, Double> mapa = new HashMap<>();
        String sql = "SELECT v.placa, SUM(c.total_pagado) as total " +
                     "FROM combustible c " +
                     "INNER JOIN vehiculos v ON c.id_vehiculo = v.id " +
                     "GROUP BY v.placa";
        
        try (Connection cn = Conexion.conectar();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                mapa.put(rs.getString("placa"), rs.getDouble("total"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return mapa;
    }
    
    
}