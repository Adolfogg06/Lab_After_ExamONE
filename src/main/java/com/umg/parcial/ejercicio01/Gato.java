package com.umg.parcial.ejercicio01;

// HERENCIA: Gato también extiende Animal, igual que Perro.
public class Gato extends Animal {

    public Gato(String nombre) {
        super(nombre);
    }

    // Misma firma de método que en Perro, pero comportamiento distinto
    // -> esto es exactamente lo que es el POLIMORFISMO.
    @Override
    public String hacerSonido() {
        return "Miau miau";
    }
}
