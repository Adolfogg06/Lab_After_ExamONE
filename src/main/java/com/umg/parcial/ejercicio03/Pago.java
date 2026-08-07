package com.umg.parcial.ejercicio03;

// Clase base para todos los tipos de pago.
public class Pago {

    protected double monto; // "protected" -> visible para las clases hijas

    public Pago(double monto) {
        this.monto = monto;
    }

    // Método pensado para ser sobreescrito con logica distinta en cada hija.
    public void procesarPago() {
        System.out.println("Procesando pago generico de Q" + monto);
    }
}
