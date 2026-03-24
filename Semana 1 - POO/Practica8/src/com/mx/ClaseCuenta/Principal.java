package com.mx.ClaseCuenta;

public class Principal {

	public static void main(String[] args) {
		//instancia
		CuentaAhorro cuenta = new CuentaAhorro("Jessica León", 2000, 5);

        cuenta.mostrarInfo();
        cuenta.calcularInteres();
    }
}

