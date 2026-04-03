package com.transporte.model.entities;

public class Vehiculo {
    private int id;
    private String placa;
    private String marca;
    private String modelo;
    private int anio;
    private String estado;

    // Constructores, Getters y Setters
    public Vehiculo() {}
    
    // Generar Getters y Setters para todos los campos...
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }
    
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    
    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    
    public int getAnio() { return anio; }
    public void setAnio(int anio) { this.anio = anio; }
    
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}