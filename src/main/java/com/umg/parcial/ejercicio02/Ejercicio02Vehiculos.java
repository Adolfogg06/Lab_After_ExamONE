package com.umg.parcial.ejercicio02;

public class Ejercicio02Vehiculos {

    public static void main(String[] args) {
        // Arreglo de tipo Vehiculo (padre) con objetos Carro y Moto (hijos)
        // -> mismo patron de POLIMORFISMO que en el ejercicio 1.
        Vehiculo[] vehiculos = new Vehiculo[2];
        vehiculos[0] = new Carro("Toyota", "Corolla", 2022, 4);
        vehiculos[1] = new Moto("Honda", "CB190R", 2023, false);

        for (Vehiculo v : vehiculos) {
            v.mostrarDatos();
        }
    }
}
