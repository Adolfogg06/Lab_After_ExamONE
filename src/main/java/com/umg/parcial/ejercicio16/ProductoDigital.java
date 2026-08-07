package com.umg.parcial.ejercicio16;

public class ProductoDigital extends Producto {

    private double tamanioMb;

    public ProductoDigital(String nombre, double precio, double tamanioMb) {
        super(nombre, precio);
        this.tamanioMb = tamanioMb;
    }

    @Override
    public void mostrarDetalle() {
        System.out.println("Producto digital: " + getNombre() + " - Q" + getPrecio()
                + " - Tamanio: " + tamanioMb + "MB");
    }
}
