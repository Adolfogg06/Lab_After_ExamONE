package com.umg.parcial.ejercicio01;

// Clase abstracta: no se puede crear un objeto "Animal" directo,
// solo sirve como molde para que otras clases hereden de ella.
public abstract class Animal {

    // Atributo privado -> ENCAPSULAMIENTO: nadie fuera de esta clase
    // puede tocar "nombre" directamente, solo a través de métodos.
    private String nombre;

    public Animal(String nombre) {
        this.nombre = nombre;
    }

    // Getter: forma controlada de leer el atributo privado.
    public String getNombre() {
        return nombre;
    }

    // Setter: forma controlada de modificar el atributo privado.
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Método abstracto: no tiene cuerpo aquí, obliga a que
    // CADA clase hija (Perro, Gato) lo implemente a su manera.
    // Esta es la base de la HERENCIA + POLIMORFISMO.
    public abstract String hacerSonido();
}
