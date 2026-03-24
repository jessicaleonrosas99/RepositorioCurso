package com.mx.ClaseAbstracta;

public class Cantante extends Artista{
	private String genero;
	boolean esSolista;
	@Override
	public void trabajar() {
		System.out.println("Trabajo de 8am a 6 pm");
		
	}
	
	
	public Cantante() {
		
	}


	public Cantante(String nombre, String apellido, int edad, int añosDeExperiencia, String genero, boolean esSolista) {
		super(nombre, apellido, edad, añosDeExperiencia);
		this.genero = genero;
		this.esSolista = esSolista;
	}


	public String getGenero() {
		return genero;
	}


	public void setGenero(String genero) {
		this.genero = genero;
	}


	public boolean isEsSolista() {
		return esSolista;
	}


	public void setEsSolista(boolean esSolista) {
		this.esSolista = esSolista;
	}


	@Override
	public String toString() {
		return "Cantante [nombre=" + nombre + ", apellido=" + apellido + ", edad=" + edad + ", añosDeExperiencia="
				+ añosDeExperiencia + ", genero=" + genero + ", esSolista=" + esSolista + "]";
	}
	
	
	
}
