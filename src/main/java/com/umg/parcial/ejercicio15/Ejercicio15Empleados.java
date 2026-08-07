package com.umg.parcial.ejercicio15;

public class Ejercicio15Empleados {

    public static void main(String[] args) {
        Empleado[] empleados = new Empleado[2];
        empleados[0] = new EmpleadoTiempoCompleto("Ana", 6500.0);
        empleados[1] = new EmpleadoPorHoras("Luis", 80, 45.0);

        for (Empleado e : empleados) {
            System.out.println(e.getNombre() + " - Pago: Q" + e.calcularPago());
        }

        // Demostracion de la validacion: intentamos crear un empleado
        // con horas negativas, esto debe lanzar la excepcion.
        try {
            Empleado invalido = new EmpleadoPorHoras("Carlos", -10, 45.0);
            System.out.println(invalido.getNombre());
        } catch (DatosInvalidosException e) {
            System.out.println("Error al crear empleado: " + e.getMessage());
        }
    }
}
