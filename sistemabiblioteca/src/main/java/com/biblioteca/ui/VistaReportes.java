package com.biblioteca.ui;

import com.biblioteca.service.ReporteService;

/**
 * HU-05: pantalla del reporte general.
 */
public class VistaReportes {
    private final Consola consola;
    private final ReporteService reporteService;

    public VistaReportes(Consola consola, ReporteService reporteService) {
        this.consola = consola;
        this.reporteService = reporteService;
    }

    public void mostrar() {
        consola.titulo("REPORTE DE LA BIBLIOTECA");
        consola.mostrar(reporteService.generar().toString());
    }
}
