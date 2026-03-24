package com.mx.Persona;

public class Persona {
	//Atributos
	private String nombre;
	private int edad;
	private String dni;
	private char sexo;
	private double peso;
	private double altura;
	
	//Atributos estáticos constantes de la clase
	private static final char SEXO_POR_DEFECTO = 'H';
	
	private static final int BAJO_PESO = -1;
	private static final int PESO_IDEAL = 0;
	private static final int SOBREPESO = 1;

	//constructor por defecto
	public Persona() {
	    this.nombre = "";
	    this.edad = 0;
	    this.sexo = SEXO_POR_DEFECTO;
	    this.peso = 0;
	    this.altura = 0;
	    generaDNI();
	}
	
	
	//Constructor con nombre, edad y sexo
	public Persona(String nombre, int edad, char sexo) {
		super();
		this.nombre = nombre;
		this.edad = edad;
		this.dni = dni;
		this.sexo = sexo;
		this.peso = 0;
		this.altura = 0;
		generaDNI();
	}
	
	//Constructor completo
	public Persona(String nombre, int edad, String dni, char sexo, double peso, double altura) {
		super();
		this.nombre = nombre;
		this.edad = edad;
		this.dni = dni;
		this.sexo = sexo;
		this.peso = peso;
		this.altura = altura;
	}
	

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	

	public void setEdad(int edad) {
		this.edad = edad;
	}


	public void setSexo(char sexo) {
		this.sexo = sexo;
	}


	public void setPeso(double peso) {
		this.peso = peso;
	}


	public void setAltura(double altura) {
		this.altura = altura;
	}


	@Override
	public String toString() {
		return "Persona [nombre=" + nombre + ", edad=" + edad + ", dni=" + dni + ", sexo=" + sexo + ", peso=" + peso
				+ ", altura=" + altura + "]";
	}


	//Metodo calcular IMC()
	public int calcularIMC() {

		
		//Si cualquiera de los dos no es válido, detiene el cálculo.
			if (altura <= 0 || peso <= 0) {
		        return 0;
		    }
	
			// Devuelve:
			// -1 si está por debajo de su peso ideal
			//  0 si está en su peso ideal
			//  1 si tiene sobrepeso
			
		    double imc = peso / (altura * altura); // formula
	
		    if (imc < 20) {
		        return BAJO_PESO; // constante -1
		    } else if (imc >= 20 && imc <= 25) {
		        return PESO_IDEAL; // constante 0
		    } else {
		        return SOBREPESO; // constante 1
		    }
		}
	
	//Método que verifica si la persona es mayor de edad
	//Devuelve true si la edad es mayor o igual a 18
	//Devuelve false si es menor de edad
	public boolean esMayorDeEdad() {
	 return edad >= 18;
	}
	
	//Método privado que valida el sexo introducido
	//Si el valor es 'H' o 'M', lo acepta
	//Si no, asigna el sexo por defecto ('H')
	//No es visible fuera de la clase
	private char comprobarSexo(char sexo) {
	
	 if (sexo == 'H' || sexo == 'M') {
	     return sexo;
	 } else {
	     return SEXO_POR_DEFECTO;
	 }
	}
	
	//Método privado que genera un DNI aleatorio
	//Genera un número de 8 cifras
	//Calcula la letra correspondiente usando el residuo % 23
	//Asigna el DNI completo al atributo de la clase
	private void generaDNI() {
	
	 int numero = (int)(Math.random() * 100000000); // número aleatorio
	
	 char[] letras = {'T','R','W','A','G','M','Y','F','P','D','X',
	                  'B','N','J','Z','S','Q','V','H','L','C',
	                  'K','E'};
	
	 char letra = letras[numero % 23]; // calcula la letra
	
	 this.dni = numero + "" + letra; // concatena número y letra
	}

}
