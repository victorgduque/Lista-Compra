package com.example.listadelacompra;

public class Item {
    private String nombre;
    private String cantidad;
    private int imagen;

    public Item(String nombre, String cantidad, int imagen) {
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.imagen = imagen;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getCantidad() { return cantidad; }
    public void setCantidad(String cantidad) { this.cantidad = cantidad; }
    public int getImagen() { return imagen; }
    public void setImagen(int imagen) { this.imagen = imagen; }
}