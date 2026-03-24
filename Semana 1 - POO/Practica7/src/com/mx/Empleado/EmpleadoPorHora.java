package com.mx.Empleado;

public class EmpleadoPorHora extends Empleado{

	 // Constructor vacío (opcional)
    public EmpleadoPorHora() {
    }

    // Constructor con parámetros correcto
    public EmpleadoPorHora(String nombre, int edad, double salario) {
        super(nombre, edad, salario);
    }

    @Override
    public void calcularBono() {
        double bono = 0;

        if (getEdad() > 25) {
            bono = (getEdad() - 25) * 100;
        }

        System.out.println("Empleado Por Horas");
        System.out.println("Nombre: " + getNombre());
        System.out.println("Bono: $" + bono);
    }

}


