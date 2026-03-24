package com.mx.ClaseAbstracta; 

public abstract class Artista {
	protected String nombre;
	protected String apellido;
	protected int edad;
	protected int añosDeExperiencia;
	
	//metodo concreto
	public void cobrar(String trabajo,double sueldo) {
		System.out.println("Trabajo como: " + trabajo + " y me pagan " + sueldo);
	}
	
	//metodo abstracto
	public abstract void trabajar();{}


	public Artista() {
	}

	public Artista(String nombre, String apellido, int edad, int añosDeExperiencia) {
		super();
		this.nombre = nombre;
		this.apellido = apellido;
		this.edad = edad;
		this.añosDeExperiencia = añosDeExperiencia;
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

	public int getAñosDeExperiencia() {
		return añosDeExperiencia;
	}

	public void setAñosDeExperiencia(int añosDeExperiencia) {
		this.añosDeExperiencia = añosDeExperiencia;
	}

	@Override
	public String toString() {
		return "Artista [nombre=" + nombre + ", apellido=" + apellido + ", edad=" + edad + ", añosDeExperiencia="
				+ añosDeExperiencia + "]";
	}
	
	
	
}
