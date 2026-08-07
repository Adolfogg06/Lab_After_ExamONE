package com.umg.parcial.ejercicio03;

public class PagoEfectivo extends Pago {

    private double montoRecibido;

    public PagoEfectivo(double monto, double montoRecibido) {
        super(monto);
        this.montoRecibido = montoRecibido;
    }

    // POLIMORFISMO: logica distinta para pago en efectivo (calcula vuelto).
    @Override
    public void procesarPago() {
        double vuelto = montoRecibido - monto;
        System.out.println("Pago en efectivo de Q" + monto + " - Vuelto: Q" + vuelto);
    }
}
