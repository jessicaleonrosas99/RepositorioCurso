package com.mx.Empleado;

public class Principal {

	public static void main(String[] args) {
		// Creamos empleados
        Empleado emp1 = new EmpleadoTiempoCompleto("Ana", 30, 10000);
        Empleado emp2 = new EmpleadoPorHora("Luis", 28, 8000);

        // Llamamos al método calcularBono() de cada empleado
        emp1.calcularBono();
        System.out.println("----------------------");
        emp2.calcularBono();
    }

}

