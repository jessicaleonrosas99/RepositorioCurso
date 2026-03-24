package com.mx.Vehiculo;

public abstract class Vehiculo {

	private String marca;
	private String modelo;
	private int anio;
	private double velocidadAcutual;
	
	
	public Vehiculo(String marca, String modelo, int anio) {
		super();
		this.marca = marca;
		this.modelo = modelo;
		this.anio = anio;
		this.velocidadAcutual = 0;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public int getAnio() {
		return anio;
	}

	public void setAnio(int anio) {
		this.anio = anio;
	}

	public double getVelocidadAcutual() {
		return velocidadAcutual;
	}

	public void setVelocidadAcutual(double velocidadAcutual) {
		this.velocidadAcutual = velocidadAcutual;
	}
	
	//Metodo concreto acelerar
	//aumenta la velocidad si el numero que pasa es positivo
	public void acelerar(double incremento) {
		if(incremento>0) {
			velocidadAcutual += incremento;
		}
	}
	
	//Metodo concreto frenar
	//evita que la velocidad quede en negativo
	public void frenar(double decremento) {
		if(decremento >0) {
		velocidadAcutual -= decremento;
			if(velocidadAcutual <0) {
				velocidadAcutual=0;
			}
		}
	}
	
	//Metodo abstracto
	public abstract double calcularConsumo(double km);
	
	//Mostrar info
	public void mostrarInfo() {
		System.out.println("Marca: " + marca);
		System.out.println("Modelo: "+ modelo);
		System.out.println("Año: " + anio);
		System.out.println("Velocidad actual: "+ velocidadAcutual);
	}
}
