package com.umg.parcial.ejercicio02;

// Clase base con ENCAPSULAMIENTO: todos los atributos son privados,
// solo se accede a ellos mediante getters y setters.
public class Vehiculo {

    private String marca;
    private String modelo;
    private int anio;

    public Vehiculo(String marca, String modelo, int anio) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    // Método pensado para ser sobreescrito (POLIMORFISMO) por las hijas.
    public void mostrarDatos() {
        System.out.println("Vehiculo: " + marca + " " + modelo + " (" + anio + ")");
    }
}
