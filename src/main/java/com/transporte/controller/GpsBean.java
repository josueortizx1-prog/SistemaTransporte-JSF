
package com.transporte.controller;


import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import org.primefaces.model.map.DefaultMapModel;
import org.primefaces.model.map.LatLng;
import org.primefaces.model.map.MapModel;
import org.primefaces.model.map.Marker;

@Named
@ViewScoped
public class GpsBean implements Serializable {

    private MapModel mapModel;
    private double lat = 15.50417; // Centro de SPS
    private double lng = -88.025;
    private String centroMapa = "15.50417, -88.025";

    @PostConstruct
    public void init() {
        mapModel = new DefaultMapModel();
        actualizarMarcador();
    }

    public void simularMovimiento() {
        // Simulamos que el vehículo avanza hacia el Noreste (rumbo a Choloma/Puerto Cortés)
        lat += 0.0005; 
        lng += 0.0003;
        actualizarMarcador();
    }

    private void actualizarMarcador() {
        mapModel.getMarkers().clear(); // Borramos la posición anterior
        LatLng coord = new LatLng(lat, lng);
        mapModel.addOverlay(new Marker(coord, "Unidad 01 - En Ruta", "camion.png"));
        centroMapa = lat + "," + lng; // Para que el mapa siga al camión
    }

    // Getters
    public MapModel getMapModel() { return mapModel; }
    public String getCentroMapa() { return centroMapa; }
}