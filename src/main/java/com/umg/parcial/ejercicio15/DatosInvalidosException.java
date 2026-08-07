package com.umg.parcial.ejercicio15;

// Excepcion sin marcar (unchecked) para no obligar a poner
// try-catch en cada calculo; se lanza en tiempo de ejecucion.
public class DatosInvalidosException extends RuntimeException {

    public DatosInvalidosException(String mensaje) {
        super(mensaje);
    }
}
