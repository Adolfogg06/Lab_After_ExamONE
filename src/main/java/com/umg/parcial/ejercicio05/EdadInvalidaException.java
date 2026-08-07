package com.umg.parcial.ejercicio05;

// Excepcion personalizada: extiende Exception para poder lanzar
// un error con un mensaje propio y significativo para este caso.
public class EdadInvalidaException extends Exception {

    public EdadInvalidaException(String mensaje) {
        super(mensaje);
    }
}
