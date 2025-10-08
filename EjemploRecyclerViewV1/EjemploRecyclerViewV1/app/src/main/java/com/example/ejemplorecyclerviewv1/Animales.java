package com.example.ejemplorecyclerviewv1;

public class Animales {
    private String nombre;
    private String urlImagen;
    private String descripcion;

    public String getNombre() {
        return nombre;
    }

    public Animales(String nombre, String descripcion, String urlImagen) {
        this.nombre = nombre;
        this.urlImagen = urlImagen;
        this.descripcion = descripcion;
    }

    public String getUrlImagen() {
        return urlImagen;
    }

    public String getDescripcion() { return descripcion;}
}
