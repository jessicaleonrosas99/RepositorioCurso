package com.mx.herencia;

public class Principal {
	public static void main(String[] args) {
		
		//instanciar Hijo
		Hijo hijo = new Hijo ("Roberto", "morales", 23, "Masculino", "Mexicana", "Cafe", "1.70");
		System.out.println(hijo);
		hijo.setEdad(27);
		hijo.setApellido("Gutierritos");
		System.out.println(hijo);
		hijo.trabajar();
		
	}
}
