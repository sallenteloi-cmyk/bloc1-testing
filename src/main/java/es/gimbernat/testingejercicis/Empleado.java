package es.gimbernat.testingejercicis;

import java.util.ArrayList;

public class Empleado {

    private String nombre;
    private boolean dentroEmpresa;
    private ArrayList<Fichaje> historial;

    // Constructor
    public Empleado(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            this.nombre = "Sin nombre";
        } else {
            this.nombre = nombre;
        }

        this.dentroEmpresa = false; // inicialmente fuera
        this.historial = new ArrayList<>();
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public boolean isDentroEmpresa() {
        return dentroEmpresa;
    }

    public ArrayList<Fichaje> getHistorial() {
        return historial;
    }

    // Fichar entrada
    public boolean ficharEntrada() {
        if (dentroEmpresa) {
            return false; // ya está dentro
        }

        dentroEmpresa = true;
        historial.add(new Fichaje(Fichaje.Tipo.ENTRADA));
        return true;
    }

    // Fichar salida
    public boolean ficharSalida() {
        if (!dentroEmpresa) {
            return false; // ya está fuera
        }

        dentroEmpresa = false;
        historial.add(new Fichaje(Fichaje.Tipo.SALIDA));
        return true;
    }
}


