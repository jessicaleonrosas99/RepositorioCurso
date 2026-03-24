package com.mx.ClaseAbstracta;

public class Actor extends Artista{

	private String nacionaliodad;
	private String genero;
	
	@Override
	public void trabajar() {
		System.out.println("Trabajo todo el día");
		
	}

	public Actor() {

	}

	public Actor(String nombre, String apellido, int edad, int añosDeExperiencia, String nacionaliodad, String genero) {
		super(nombre, apellido, edad, añosDeExperiencia);
		this.nacionaliodad = nacionaliodad;
		this.genero = genero;
	}

	public String getNacionaliodad() {
		return nacionaliodad;
	}

	public void setNacionaliodad(String nacionaliodad) {
		this.nacionaliodad = nacionaliodad;
	}

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}

	@Override
	public String toString() {
		return "Actor [nombre=" + nombre + ", apellido=" + apellido + ", edad=" + edad + ", añosDeExperiencia="
				+ añosDeExperiencia + ", nacionaliodad=" + nacionaliodad + ", genero=" + genero + "]";
	}
	

}
