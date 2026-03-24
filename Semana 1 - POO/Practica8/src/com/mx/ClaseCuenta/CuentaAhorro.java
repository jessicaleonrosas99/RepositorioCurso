package com.mx.ClaseCuenta;

public class CuentaAhorro extends Cuenta{

	private double tasaInteres;

	public CuentaAhorro() {
		super();
	}

	
	public CuentaAhorro(String titular, double cantidad, double tasaInteres) {
	    super(titular, cantidad);
	    this.tasaInteres = tasaInteres;
	}

	public double getTasaInteres() {
		return tasaInteres;
	}

	public void setTasaInteres(double tasaInteres) {
		this.tasaInteres = tasaInteres;
	}
	
	//muestra el interes generado
	public void calcularInteres() {
        double interes = getCantidad() * tasaInteres / 100;
        System.out.println("Interés generado: " + interes);
    }
	
	
}
