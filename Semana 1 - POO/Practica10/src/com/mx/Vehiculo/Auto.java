package com.mx.Vehiculo;

public class Auto extends Vehiculo{
	
	private String tipoCombustible;
	

	public Auto(String marca, String modelo, int anio, String tipoCombustible) {
		super(marca, modelo, anio);
		this.tipoCombustible = tipoCombustible;
	}


	public String getTipoCombustible() {
		return tipoCombustible;
	}



	public void setTipoCombustible(String tipoCombustible) {
		this.tipoCombustible = tipoCombustible;
	}



	@Override
	public double calcularConsumo(double km) {
		double rendimiento;
		
		switch (tipoCombustible) { //revisa el valor de la variable tipoCombustible
		case "gasolina": //si el valor es gasolina
			rendimiento=12; //entonces
			break;
		case "hibrido":
			rendimiento=20;
			break;
		case "electrico":
			rendimiento=50;
			break;
		default:
			rendimiento=10; //si el valor no es ninguno entonces usa rendimiento=10
			break;
		}
		return km/rendimiento;
	}
	
	
	
}
