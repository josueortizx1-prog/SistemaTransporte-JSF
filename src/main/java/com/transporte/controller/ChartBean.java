package com.transporte.controller;

import com.transporte.model.dao.ReporteDAO;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped; // Cambiado a ViewScoped para mejor persistencia
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.primefaces.model.charts.ChartData;
import org.primefaces.model.charts.bar.BarChartDataSet;
import org.primefaces.model.charts.bar.BarChartModel;
import org.primefaces.model.charts.donut.DonutChartDataSet;
import org.primefaces.model.charts.donut.DonutChartModel;

@Named
@ViewScoped
public class ChartBean implements Serializable {

    private DonutChartModel donutModel; // Gráfica de Marcas
    private BarChartModel barModel;     // Gráfica de Combustible
    private ReporteDAO dao = new ReporteDAO();

    @PostConstruct
    public void init() {
        crearDonutModel();
        crearBarModel();
    }

    private void crearDonutModel() {
        donutModel = new DonutChartModel();
        ChartData data = new ChartData();
        DonutChartDataSet dataSet = new DonutChartDataSet();
        
        Map<String, Integer> reporte = dao.obtenerConteoPorMarca();
        List<Number> valores = new ArrayList<>(reporte.values());
        dataSet.setData(valores);
        
        List<String> bgColors = new ArrayList<>();
        bgColors.add("rgb(255, 99, 132)");
        bgColors.add("rgb(54, 162, 235)");
        bgColors.add("rgb(255, 205, 86)");
        dataSet.setBackgroundColor(bgColors);

        data.addChartDataSet(dataSet);
        data.setLabels(new ArrayList<>(reporte.keySet()));
        donutModel.setData(data);
    }

    private void crearBarModel() {
        barModel = new BarChartModel();
        ChartData data = new ChartData();
        BarChartDataSet barDataSet = new BarChartDataSet();
        barDataSet.setLabel("Gastos de Combustible (Lps)");

        Map<String, Double> datos = dao.obtenerGastosCombustible();
        List<Number> valores = new ArrayList<>();
        List<String> etiquetas = new ArrayList<>();
        List<String> colores = new ArrayList<>();

        datos.forEach((placa, total) -> {
            etiquetas.add(placa);
            valores.add(total);
            colores.add("rgba(75, 192, 192, 0.6)"); // Color verde agua para las barras
        });

        barDataSet.setData(valores);
        barDataSet.setBackgroundColor(colores);
        data.addChartDataSet(barDataSet);
        data.setLabels(etiquetas);
        barModel.setData(data);
    }

    // --- GETTERS Y SETTERS ---
    public DonutChartModel getDonutModel() { return donutModel; }
    public void setDonutModel(DonutChartModel donutModel) { this.donutModel = donutModel; }

    public BarChartModel getBarModel() { return barModel; }
    public void setBarModel(BarChartModel barModel) { this.barModel = barModel; }
}