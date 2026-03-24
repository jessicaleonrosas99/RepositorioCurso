package com.mx.Empleado;

public class Empleado {

	private int noEmpleado; //clave
	private String nombre;
	private String apellido;
	private int edad;
	private long telefono;
	private String departamento;
	private String puesto;
	
	public Empleado() {
		
	}
	
	public Empleado(int noEmpleado, String nombre, String apellido, int edad, long telefono, String departamento,
			String puesto) {
		super();
		this.noEmpleado = noEmpleado;
		this.nombre = nombre;
		this.apellido = apellido;
		this.edad = edad;
		this.telefono = telefono;
		this.departamento = departamento;
		this.puesto = puesto;
	}

	//crear una sobrecarga de constructores: para tener un constrctor que solo me permita pasar la clave del
	//empleado
	
	public Empleado(int noEmpleado) {
		this.noEmpleado = noEmpleado;
	}

	public int getNoEmpleado() {
		return noEmpleado;
	}

	public void setNoEmpleado(int noEmpleado) {
		this.noEmpleado = noEmpleado;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public long getTelefono() {
		return telefono;
	}

	public void setTelefono(long telefono) {
		this.telefono = telefono;
	}

	public String getDepartamento() {
		return departamento;
	}

	public void setDepartamento(String departamento) {
		this.departamento = departamento;
	}

	public String getPuesto() {
		return puesto;
	}

	public void setPuesto(String puesto) {
		this.puesto = puesto;
	}

	@Override
	public String toString() {
		return "Empleado [noEmpleado=" + noEmpleado + ", nombre=" + nombre + ", apellido=" + apellido + ", edad=" + edad
				+ ", telefono=" + telefono + ", departamento=" + departamento + ", puesto=" + puesto + "]";
	}

	
}
