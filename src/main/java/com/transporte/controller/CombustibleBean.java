
package com.transporte.controller;

import com.transporte.model.entities.*;

import com.transporte.model.dao.CombustibleDAO;
import com.transporte.model.dao.VehiculoDAO;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class CombustibleBean implements Serializable {
    private Combustible combustible = new Combustible();
    private List<Combustible> listaCombustible;
    private List<Vehiculo> listaVehiculos;
    
    private CombustibleDAO dao = new CombustibleDAO();
    private VehiculoDAO vDao = new VehiculoDAO();

    @PostConstruct
    public void init() {
        listaCombustible = dao.listar();
        listaVehiculos = vDao.listar();
    }

    public void calcularTotal() {
        combustible.setTotalPagado(combustible.getGalones() * combustible.getPrecioGalon());
    }

    public void registrar() {
        dao.guardar(combustible);
        combustible = new Combustible();
        listaCombustible = dao.listar();
    }

    public Combustible getCombustible() {
        return combustible;
    }

    public List<Combustible> getListaCombustible() {
        return listaCombustible;
    }

    public List<Vehiculo> getListaVehiculos() {
        return listaVehiculos;
    }

    public CombustibleDAO getDao() {
        return dao;
    }

    public VehiculoDAO getvDao() {
        return vDao;
    }

    public void setCombustible(Combustible combustible) {
        this.combustible = combustible;
    }

    public void setListaCombustible(List<Combustible> listaCombustible) {
        this.listaCombustible = listaCombustible;
    }

    public void setListaVehiculos(List<Vehiculo> listaVehiculos) {
        this.listaVehiculos = listaVehiculos;
    }

    public void setDao(CombustibleDAO dao) {
        this.dao = dao;
    }

    public void setvDao(VehiculoDAO vDao) {
        this.vDao = vDao;
    }
    
    
}
