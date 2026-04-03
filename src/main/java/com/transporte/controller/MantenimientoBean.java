
package com.transporte.controller;

import com.transporte.model.dao.MantenimientoDAO;
import com.transporte.model.entities.Ruta;
import com.transporte.model.dao.RutaDAO;
import com.transporte.model.dao.VehiculoDAO;
import com.transporte.model.entities.Mantenimiento;
import com.transporte.model.entities.Vehiculo;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class MantenimientoBean implements Serializable {
    private Mantenimiento mantenimiento = new Mantenimiento();
    private List<Mantenimiento> listaMantenimientos;
    private List<Vehiculo> listaVehiculos; // Para el combo box
    
    private MantenimientoDAO dao = new MantenimientoDAO();
    private VehiculoDAO vDao = new VehiculoDAO();

    @PostConstruct
    public void init() {
        listaMantenimientos = dao.listar();
        listaVehiculos = vDao.listar(); // Traemos los vehículos existentes
    }

    public void registrar() {
        dao.guardar(mantenimiento);
        mantenimiento = new Mantenimiento();
        listaMantenimientos = dao.listar();
    }
    // Getters y Setters...

    public Mantenimiento getMantenimiento() {
        return mantenimiento;
    }

    public List<Mantenimiento> getListaMantenimientos() {
        return listaMantenimientos;
    }

    public List<Vehiculo> getListaVehiculos() {
        return listaVehiculos;
    }

    public MantenimientoDAO getDao() {
        return dao;
    }

    public VehiculoDAO getvDao() {
        return vDao;
    }

    public void setMantenimiento(Mantenimiento mantenimiento) {
        this.mantenimiento = mantenimiento;
    }

    public void setListaMantenimientos(List<Mantenimiento> listaMantenimientos) {
        this.listaMantenimientos = listaMantenimientos;
    }

    public void setListaVehiculos(List<Vehiculo> listaVehiculos) {
        this.listaVehiculos = listaVehiculos;
    }

    public void setDao(MantenimientoDAO dao) {
        this.dao = dao;
    }

    public void setvDao(VehiculoDAO vDao) {
        this.vDao = vDao;
    }
    
    
    
}
