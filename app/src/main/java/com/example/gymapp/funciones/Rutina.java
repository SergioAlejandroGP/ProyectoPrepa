package com.example.gymapp.funciones;

public class Rutina {
    private String nombre;
    private String descripcion;
    private String ejercicios;
    private String repeticiones;
    private String descansos;

    public Rutina(String nombre, String descripcion, String ejercicios, String repeticiones, String descansos) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.ejercicios = ejercicios;
        this.repeticiones = repeticiones;
        this.descansos = descansos;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEjercicios() {
        return ejercicios;
    }

    public void setEjercicios(String ejercicios) {
        this.ejercicios = ejercicios;
    }

    public String getRepeticiones() {
        return repeticiones;
    }

    public void setRepeticiones(String repeticiones) {
        this.repeticiones = repeticiones;
    }

    public String getDescansos() {
        return descansos;
    }

    public void setDescansos(String descansos) {
        this.descansos = descansos;
    }
}
