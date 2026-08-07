package com.umg.parcial.ejercicio16;

public class ProductoFisico extends Producto {

    private double pesoKg;

    public ProductoFisico(String nombre, double precio, double pesoKg) {
        super(nombre, precio);
        this.pesoKg = pesoKg;
    }

    @Override
    public void mostrarDetalle() {
        System.out.println("Producto fisico: " + getNombre() + " - Q" + getPrecio()
                + " - Peso: " + pesoKg + "kg");
    }
}
