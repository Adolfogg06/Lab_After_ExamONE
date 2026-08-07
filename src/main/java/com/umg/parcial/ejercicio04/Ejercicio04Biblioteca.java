package com.umg.parcial.ejercicio04;

public class Ejercicio04Biblioteca {

    public static void main(String[] args) {
        Material[] materiales = new Material[2];
        materiales[0] = new Libro("Cien anios de soledad", "Gabriel Garcia Marquez", 471);
        materiales[1] = new Revista("National Geographic", "Varios autores", 245);

        for (Material m : materiales) {
            m.mostrarInformacion();
        }
    }
}
