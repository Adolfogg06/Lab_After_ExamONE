package com.umg.parcial.ejercicio01;

// HERENCIA: Perro "extiende" (hereda de) Animal.
// Esto significa que Perro ya tiene nombre, getNombre() y setNombre()
// sin tener que volver a escribirlos.
public class Perro extends Animal {

    public Perro(String nombre) {
        // super(...) llama al constructor de la clase padre (Animal).
        super(nombre);
    }

    // @Override + implementación propia -> POLIMORFISMO:
    // Perro define hacerSonido() a SU manera, distinta a la de Gato.
    @Override
    public String hacerSonido() {
        return "Guau guau";
    }
}
