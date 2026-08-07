package com.umg.parcial.ejercicio07;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Ejercicio07EntradaNumerica {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un numero entero: ");
        try {
            int numero = sc.nextInt();
            System.out.println("Numero ingresado correctamente: " + numero);
        } catch (InputMismatchException e) {
            // Se lanza automaticamente cuando el usuario escribe texto
            // en vez de un numero (por ejemplo, "hola" en lugar de "5").
            System.out.println("Error: debe ingresar un numero entero valido.");
        }

        sc.close();
    }
}
