package com.mx.Empleado;

import java.util.HashMap;

public class Implementacion implements IMetodos{

	//Declaracion de HashMap como estructura de datos
	/*Sintaxis
	 * HashMap<Clave, Valor> nombreHash= HashMap<Clave, Valor>
	 * <> -> operador diamante
	 * clave -> KeyDataType : clase contenedora del dato primitivo de mi clave
	 * Valor -> ValueDataType: El nombre de la clase
	 * nombreHash -> nombre del hash y el asignado por el programador
	 * new -> manda a llamar al constructor
	 */
	HashMap<Integer, Empleado> hash = new HashMap<Integer, Empleado>();
	@Override
	public void create(Empleado empleado) {
		hash.put(empleado.getNoEmpleado(), empleado);
		
	}

	@Override
	public void read() {
		System.out.println(hash);
		
	}

	@Override
	public void update(Empleado empleado) {
		hash.put(empleado.getNoEmpleado(), empleado); //.put remplaza el valor
		
	}

	@Override
	public void delete(Empleado empleado) {
		hash.remove(empleado.getNoEmpleado());
		
	}

	@Override
	public Empleado find(Empleado empleado) {
		
		return hash.get(empleado.getNoEmpleado());
	}
	//metodo personalizado contar
	public void count() {
		System.out.println("Existen "+ hash.size() + " empleados registrados");
	}

}
