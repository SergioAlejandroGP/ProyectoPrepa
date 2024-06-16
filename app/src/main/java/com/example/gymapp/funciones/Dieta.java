
package com.example.gymapp.funciones;

public class Dieta {
    private String nombre;
    private String descripcion;
    private String informacionCientifica;

    public Dieta(String nombre, String descripcion, String informacionCientifica) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.informacionCientifica = informacionCientifica;
    }

    // Getters y setters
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

    public String getInformacionCientifica() {
        return informacionCientifica;
    }

    public void setInformacionCientifica(String informacionCientifica) {
        this.informacionCientifica = informacionCientifica;
    }
}
