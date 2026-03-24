package com.mx.Persona;

import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        // Pedimos datos por teclado
        System.out.println("Ingresa tu nombre:");
        String nombre = sc.nextLine();

        System.out.println("Ingresa tu edad:");
        int edad = sc.nextInt();

        System.out.println("Ingresa tu sexo (H/M):");
        char sexo = sc.next().charAt(0);

        System.out.println("Ingresa tu peso:");
        double peso = sc.nextDouble();

        System.out.println("Ingresa tu altura:");
        double altura = sc.nextDouble();

        // Creamos los 3 objetos

        // Objeto con todos los datos
        Persona persona1 = new Persona(nombre, edad, sexo);
        persona1.setPeso(peso);
        persona1.setAltura(altura);

        // Objeto sin peso ni altura
        Persona persona2 = new Persona(nombre, edad, sexo);

        // Objeto por defecto
        Persona persona3 = new Persona();
        persona3.setNombre("Jessica");
        persona3.setEdad(22);
        persona3.setSexo('M');
        persona3.setPeso(60);
        persona3.setAltura(1.65);

        // Evaluamos cada persona
        comprobarPersona(persona1);
        comprobarPersona(persona2);
        comprobarPersona(persona3);

        sc.close();
    }

    // Método auxiliar para evitar repetir código
    public static void comprobarPersona(Persona p) {

        System.out.println("---------------------");

        // IMC
        int resultado = p.calcularIMC();

        if (resultado == -1) {
            System.out.println("Está por debajo de su peso ideal.");
        } else if (resultado == 0) {
            System.out.println("Está en su peso ideal.");
        } else {
            System.out.println("Tiene sobrepeso.");
        }

        // Mayor de edad
        if (p.esMayorDeEdad()) {
            System.out.println("Es mayor de edad.");
        } else {
            System.out.println("Es menor de edad.");
        }

        // Mostrar información
        System.out.println(p.toString());
    }

}
