package com.mx.Empleado;

public class EmpleadoTiempoCompleto extends Empleado{

	// Constructor con parámetros correcto
	public EmpleadoTiempoCompleto(String nombre, int edad, double salario) {
        super(nombre, edad, salario);
    }

    @Override
    public void calcularBono() {

        double bono = getSalario() * 0.20;

        System.out.println("Empleado Tiempo Completo");
        System.out.println("Nombre: " + getNombre());
        System.out.println("Bono: $" + bono);
    }

}
