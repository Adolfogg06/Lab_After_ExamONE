package com.umg.parcial.ejercicio02;

// HERENCIA: Carro reutiliza marca, modelo y anio de Vehiculo.
public class Carro extends Vehiculo {

    private int numeroPuertas;

    public Carro(String marca, String modelo, int anio, int numeroPuertas) {
        super(marca, modelo, anio); // reutiliza el constructor del padre
        this.numeroPuertas = numeroPuertas;
    }

    // POLIMORFISMO: mismo nombre de método que en Vehiculo y en Moto,
    // pero cada clase imprime algo distinto.
    @Override
    public void mostrarDatos() {
        System.out.println("Carro: " + getMarca() + " " + getModelo()
                + " (" + getAnio() + ") - Puertas: " + numeroPuertas);
    }
}
