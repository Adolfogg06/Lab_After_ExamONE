package com.umg.parcial.ejercicio16;

public class Ejercicio16Productos {

    public static void main(String[] args) {
        Producto[] productos = new Producto[2];
        productos[0] = new ProductoFisico("Mouse inalambrico", 120.0, 0.15);
        productos[1] = new ProductoDigital("Curso de Java", 250.0, 850.0);

        for (Producto p : productos) {
            p.mostrarDetalle();
        }
    }
}
