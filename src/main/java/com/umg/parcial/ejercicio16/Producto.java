package com.umg.parcial.ejercicio16;

public class Producto {

    private String nombre; // ENCAPSULAMIENTO: privado + getters/setters
    private double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void mostrarDetalle() {
        System.out.println("Producto: " + nombre + " - Q" + precio);
    }
}
