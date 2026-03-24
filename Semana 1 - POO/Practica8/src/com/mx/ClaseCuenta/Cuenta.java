package com.mx.ClaseCuenta;

public class Cuenta {
	private String titular;
	private double cantidad;
	
	public Cuenta() {
	}
	//Si la cantidad inicial es negativa debera guardarse como 0
	public Cuenta(String titular, Double cantidad) {
		this.titular = titular;
		
		if (cantidad < 0) {
	        this.cantidad = 0;
	    } else {
	        this.cantidad = cantidad;
	    }
		
	}
	public String getTitular() {
		return titular;
	}
	public void setTitular(String titular) {
		this.titular = titular;
	}
	public Double getCantidad() {
		return cantidad;
	}
	//si el valor es negativo, debe almacenarse como 0
	public void setCantidad(Double cantidad) {
		if (cantidad < 0) {
	        this.cantidad = 0;
	    } else {
	        this.cantidad = cantidad;
	    }
	}
	
	//Imprimir la informacion de la cuenta
	public void mostrarInfo() {
	    System.out.println("Titular: " + titular);
	    System.out.println("Cantidad: " + cantidad);
	}
	
}
