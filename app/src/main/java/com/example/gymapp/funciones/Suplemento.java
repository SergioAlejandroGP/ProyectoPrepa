package com.example.gymapp.funciones;

public class Suplemento {
    private String nombre;
    private String descripcion;
    private String infoCientifica;
    private int imagen;

    public Suplemento(String nombre, String descripcion, String infoCientifica, int imagen) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.infoCientifica = infoCientifica;
        this.imagen = imagen;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getInfoCientifica() {
        return infoCientifica;
    }

    public int getImagen() {
        return imagen;
    }
}
