package com.umg.parcial.ejercicio05;

import java.util.Scanner;

public class Ejercicio05ValidacionEdad {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese su edad: ");
        int edad = sc.nextInt();

        // try: bloque donde puede ocurrir el error.
        try {
            validarEdad(edad);
            System.out.println("Edad valida: " + edad + " anios");
        } catch (EdadInvalidaException e) {
            // catch: aqui se maneja el error de forma controlada,
            // en vez de que el programa se detenga con un crash feo.
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }

    // Lanza una excepcion personalizada si la edad no es valida.
    private static void validarEdad(int edad) throws EdadInvalidaException {
        if (edad < 0) {
            throw new EdadInvalidaException("La edad no puede ser negativa (recibido: " + edad + ")");
        }
    }
}
