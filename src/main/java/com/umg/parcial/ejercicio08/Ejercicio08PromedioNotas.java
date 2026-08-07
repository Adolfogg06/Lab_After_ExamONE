package com.umg.parcial.ejercicio08;

import java.util.Scanner;

public class Ejercicio08PromedioNotas {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] notas = new double[5]; // arreglo de 5 posiciones
        double suma = 0;

        for (int i = 0; i < notas.length; i++) {
            System.out.print("Ingrese la nota " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
            suma += notas[i];
        }

        double promedio = suma / notas.length;
        System.out.println("Promedio: " + promedio);

        sc.close();
    }
}
