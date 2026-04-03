/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.transporte.model.entities;

import java.io.Serializable;
import java.util.Date;
public class GpsSimulado implements Serializable {
    private double lat;
    private double lng;
    private String placa;

    public GpsSimulado(double lat, double lng, String placa) {
        this.lat = lat;
        this.lng = lng;
        this.placa = placa;
    }
    // Getters y Setters...

    public double getLat() {
        return lat;
    }

    public double getLng() {
        return lng;
    }

    public String getPlaca() {
        return placa;
    }

    public void setLat(double lat) {
        this.lat = lat;
    }

    public void setLng(double lng) {
        this.lng = lng;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }
    
    
}
