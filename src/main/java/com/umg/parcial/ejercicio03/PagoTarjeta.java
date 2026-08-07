package com.umg.parcial.ejercicio03;

public class PagoTarjeta extends Pago {

    private String numeroTarjeta;

    public PagoTarjeta(double monto, String numeroTarjeta) {
        super(monto);
        this.numeroTarjeta = numeroTarjeta;
    }

    // POLIMORFISMO: logica distinta para pago con tarjeta.
    @Override
    public void procesarPago() {
        String ultimosDigitos = numeroTarjeta.substring(numeroTarjeta.length() - 4);
        System.out.println("Cobrando Q" + monto + " a la tarjeta terminada en " + ultimosDigitos);
    }
}
