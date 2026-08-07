package com.umg.parcial.ejercicio01;

public class Ejercicio01Animales {

    public static void main(String[] args) {

        // POLIMORFISMO: el arreglo es de tipo "Animal" (la clase padre),
        // pero guarda objetos "Perro" y "Gato" (clases hijas).
        // Java sabe en tiempo de ejecución cuál hacerSonido() usar.
        Animal[] animales = new Animal[2];
        animales[0] = new Perro("Firulais");
        animales[1] = new Gato("Michi");

        // Recorremos el arreglo tratando a todos como "Animal",
        // sin importar si son Perro o Gato.
        for (Animal animal : animales) {
            System.out.println(animal.getNombre() + " dice: " + animal.hacerSonido());
        }
    }
}
