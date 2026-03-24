package com.mx.Vehiculo;

public class Principal {

	public static void main(String[] args) {
		Vehiculo auto = new Auto("Toyota", "Corolla", 2021, "gasolina");
		Vehiculo moto = new Motocicleta("Yamaha", "R4", 2022, 300);
		Vehiculo camion = new Camion("Mercedes", "FH", 2022, 15);
		
		//Arreglo array de tipo vehiculo, la lista uede guardar cualquier tipo que sea vehiculo
		Vehiculo[] lista = {auto, moto, camion};
		
		//Recorre el arreglo
		for(Vehiculo v : lista) {
			System.out.println("----------");
			v.mostrarInfo();
			double consumo = v.calcularConsumo(100); //calcula cuanto consume este vehiculo en 100 km
			System.out.println("Consumo en 100 km: " + consumo);
		}
		
		

	}

}
