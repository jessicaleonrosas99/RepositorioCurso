package com.mx.Empleado;

public class Principal {

	public static void main(String[] args) {
		//instanciar empleado
		Empleado emp1 = new Empleado(2021, "German", "Gutierrez",34, 65545343L, "Finanzas", "Aux. Contable");
		Empleado emp2 = new Empleado(2026, "Alan", "Ruiz", 30, 5512965123l, "TI", "Developer");
		Empleado emp3 = new Empleado(2000, "Yair", "Velasco", 26, 7751902345L, "Finanzas", "Analista de Datos");
		Empleado emp4 = new Empleado(2027, "Gerardo", "Coeto", 30, 5546558554L, "Finanzas","aux contable");
		Empleado emp5 = new Empleado(2024, "Jose", "Tolentino",54, 5323424L, "Sistemas", "Soporte Tecnico");

		//instanciar implementacion
		Implementacion imp = new Implementacion();
		
		//objeto auxiliar
		Empleado auxE = null;
		
		//crear
		imp.create(emp1);
		imp.create(emp2);
		imp.create(emp3);
		imp.create(emp4);
		imp.create(emp5);
		
		//leer
		imp.read();
		
		//buscar
		auxE = new Empleado(2000);
		auxE = imp.find(auxE);
		System.out.println("Objeto encontrado\n"+ auxE);
		
		//editar
		auxE = new Empleado(2026);
		auxE = imp.find(auxE);
		auxE.setEdad(31);
		auxE.setApellido("Gutierritos");
		imp.update(auxE);
		System.out.println("Edicion exitosa\n" + auxE);
		
		//eliminar
		auxE = new Empleado(2021);
		imp.delete(auxE);
		System.out.println("Lista actualizada");
		imp.read();
		
		//contar
		imp.count();

	}

}
