package com.umg.parcial.ejercicio11;

import java.util.Scanner;

public class Ejercicio11ClasificacionEdad {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese su edad: ");
        int edad = sc.nextInt();

        if (edad < 13) {
            System.out.println("Clasificacion: Nino");
        } else if (edad < 18) {
            System.out.println("Clasificacion: Adolescente");
        } else {
            System.out.println("Clasificacion: Adulto");
        }

        sc.close();
    }
}
