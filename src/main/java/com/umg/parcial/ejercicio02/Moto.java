package com.umg.parcial.ejercicio02;

public class Moto extends Vehiculo {

    private boolean tieneSidecar;

    public Moto(String marca, String modelo, int anio, boolean tieneSidecar) {
        super(marca, modelo, anio);
        this.tieneSidecar = tieneSidecar;
    }

    @Override
    public void mostrarDatos() {
        System.out.println("Moto: " + getMarca() + " " + getModelo()
                + " (" + getAnio() + ") - Sidecar: " + (tieneSidecar ? "si" : "no"));
    }
}
