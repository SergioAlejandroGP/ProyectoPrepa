package com.example.gymapp.funciones;

public class Rutina {
    private String nombre;
    private String descripcion;
    private String ejercicios;
    private String seriesRepeticiones;
    private String descanso;

    public Rutina(String nombre, String descripcion, String ejercicios, String seriesRepeticiones, String descanso) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.ejercicios = ejercicios;
        this.seriesRepeticiones = seriesRepeticiones;
        this.descanso = descanso;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getEjercicios() {
        return ejercicios;
    }

    public String getSeriesRepeticiones() {
        return seriesRepeticiones;
    }

    public String getDescanso() {
        return descanso;
    }
}
