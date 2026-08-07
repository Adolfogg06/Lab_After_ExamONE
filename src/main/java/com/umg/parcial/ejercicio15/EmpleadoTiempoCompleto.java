package com.umg.parcial.ejercicio15;

public class EmpleadoTiempoCompleto extends Empleado {

    private double salarioMensual;

    public EmpleadoTiempoCompleto(String nombre, double salarioMensual) {
        super(nombre);
        // VALIDACION: si el dato no tiene sentido, se lanza una excepcion
        // en vez de dejar que el objeto quede en un estado invalido.
        if (salarioMensual < 0) {
            throw new DatosInvalidosException("El salario no puede ser negativo: " + salarioMensual);
        }
        this.salarioMensual = salarioMensual;
    }

    @Override
    public double calcularPago() {
        return salarioMensual;
    }
}
