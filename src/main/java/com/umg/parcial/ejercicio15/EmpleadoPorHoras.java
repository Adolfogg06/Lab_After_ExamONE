package com.umg.parcial.ejercicio15;

public class EmpleadoPorHoras extends Empleado {

    private double horasTrabajadas;
    private double pagoPorHora;

    public EmpleadoPorHoras(String nombre, double horasTrabajadas, double pagoPorHora) {
        super(nombre);
        if (horasTrabajadas < 0) {
            throw new DatosInvalidosException("Las horas no pueden ser negativas: " + horasTrabajadas);
        }
        this.horasTrabajadas = horasTrabajadas;
        this.pagoPorHora = pagoPorHora;
    }

    @Override
    public double calcularPago() {
        return horasTrabajadas * pagoPorHora;
    }
}
