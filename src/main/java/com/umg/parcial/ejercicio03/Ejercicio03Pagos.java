package com.umg.parcial.ejercicio03;

public class Ejercicio03Pagos {

    public static void main(String[] args) {
        Pago[] pagos = new Pago[2];
        pagos[0] = new PagoTarjeta(150.0, "4111111111111234");
        pagos[1] = new PagoEfectivo(80.0, 100.0);

        for (Pago p : pagos) {
            p.procesarPago();
        }
    }
}
