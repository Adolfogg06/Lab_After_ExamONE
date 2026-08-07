package com.umg.parcial.ejercicio15;

// Clase abstracta: define lo comun a todos los empleados,
// pero cada tipo calcula su pago de forma distinta.
public abstract class Empleado {

    private String nombre; // ENCAPSULAMIENTO

    public Empleado(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    // Metodo abstracto: cada hija DEBE implementarlo -> POLIMORFISMO.
    public abstract double calcularPago();
}
