package com.mx.Vehiculo;

public class Motocicleta extends Vehiculo {

	private int cilindraje;
	
	
	public Motocicleta(String marca, String modelo, int anio, int cilindraje) {
		super(marca, modelo, anio);
		this.cilindraje = cilindraje;
	}


	public int getCilindraje() {
		return cilindraje;
	}



	public void setCilindraje(int cilindraje) {
		this.cilindraje = cilindraje;
	}


	@Override
	public double calcularConsumo(double km) {
		double rendimiento;
		if(cilindraje>250) {
			rendimiento=25;
		}else {
			rendimiento=40;
		}
		return km/rendimiento; //devuelve cuanto combustible se necesita recorrer cierta distancia
	}

}
