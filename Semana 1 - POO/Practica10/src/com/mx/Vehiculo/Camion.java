package com.mx.Vehiculo;

public class Camion extends Vehiculo {

	private double capacidadCarga;
	
	
	public Camion(String marca, String modelo, int anio, double capacidadCarga) {
		super(marca, modelo, anio);
		this.capacidadCarga = capacidadCarga;
	}


	public double getCapacidadCarga() {
		return capacidadCarga;
	}



	public void setCapacidadCarga(double capacidadCarga) {
		this.capacidadCarga = capacidadCarga;
	}



	@Override
	public double calcularConsumo(double km) {
		double rendimiento;
		
		if(capacidadCarga>10) { //si el camion tiene mas de 10 toneladas de carga -> rinde 5 km por litro
			rendimiento=5;
		}else {
			rendimiento=8;
		}
		return km/rendimiento;
	}

}
