package com.umg.parcial.ejercicio12;

import java.util.Scanner;

public class Ejercicio12MenuBasico {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        // do-while: el menu se muestra al menos una vez,
        // y se repite mientras el usuario no elija salir (opcion 3).
        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Sumar");
            System.out.println("2. Restar");
            System.out.println("3. Salir");
            System.out.print("Elija una opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el primer numero: ");
                    double a = sc.nextDouble();
                    System.out.print("Ingrese el segundo numero: ");
                    double b = sc.nextDouble();
                    System.out.println("Resultado: " + (a + b));
                    break;
                case 2:
                    System.out.print("Ingrese el primer numero: ");
                    double c = sc.nextDouble();
                    System.out.print("Ingrese el segundo numero: ");
                    double d = sc.nextDouble();
                    System.out.println("Resultado: " + (c - d));
                    break;
                case 3:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion invalida.");
            }
        } while (opcion != 3);

        sc.close();
    }
}
