package com.mx.Alumnos;

public class Alumno {
	//Atributos
	private String nombre;
	private String escuela;
	private int edad;
	private int matricula;
	private long telefono;
	
	//Constructor vacio
	public Alumno () {
	}

	//Constructor parametrizado
	public Alumno(String nombre, String escuela, int edad, int matricula, long telefono) {
		this.nombre = nombre;
		this.escuela = escuela;
		this.edad = edad;
		this.matricula = matricula;
		this.telefono = telefono;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getEscuela() {
		return escuela;
	}

	public void setEscuela(String escuela) {
		this.escuela = escuela;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public int getMatricula() {
		return matricula;
	}

	public void setMatricula(int matricula) {
		this.matricula = matricula;
	}

	public long getTelefono() {
		return telefono;
	}

	public void setTelefono(long telefono) {
		this.telefono = telefono;
	}

	@Override
	public String toString() {
		return "Alumno [nombre=" + nombre + ", escuela=" + escuela + ", edad=" + edad + ", matricula=" + matricula
				+ ", telefono=" + telefono + "]\n";
	}

	
	
	
}
