package com.umg.parcial.ejercicio06;

import java.util.Scanner;

public class Ejercicio06DivisionSegura {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el numerador: ");
        double numerador = sc.nextDouble();

        System.out.print("Ingrese el denominador: ");
        double denominador = sc.nextDouble();

        try {
            // Dividir entre 0.0 con "double" no lanza excepcion en Java
            // (da Infinity), por eso validamos nosotros mismos y lanzamos
            // ArithmeticException a proposito para manejarla con catch.
            if (denominador == 0) {
                throw new ArithmeticException("No se puede dividir entre cero");
            }
            double resultado = numerador / denominador;
            System.out.println("Resultado: " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
