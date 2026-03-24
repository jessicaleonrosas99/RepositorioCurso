package com.mx.herencia;

public class Padre {
//protectec porque los atributos y metodos accederan a una clase
	
		protected String nombre;
		protected String apellido;
		protected int edad;
		protected String genero;
		protected String nacionalidad;
		
		public Padre () {
			
		}

		public Padre(String nombre, String apellido, int edad, String genero, String nacionalidad) {
			super();
			this.nombre = nombre;
			this.apellido = apellido;
			this.edad = edad;
			this.genero = genero;
			this.nacionalidad = nacionalidad;
		}

		public String getNombre() {
			return nombre;
		}

		public void setNombre(String nombre) {
			this.nombre = nombre;
		}

		public String getApellido() {
			return apellido;
		}

		public void setApellido(String apellido) {
			this.apellido = apellido;
		}

		public int getEdad() {
			return edad;
		}

		public void setEdad(int edad) {
			this.edad = edad;
		}

		public String getGenero() {
			return genero;
		}

		public void setGenero(String genero) {
			this.genero = genero;
		}

		public String getNacionalidad() {
			return nacionalidad;
		}

		public void setNacionalidad(String nacionalidad) {
			this.nacionalidad = nacionalidad;
		}

		@Override
		public String toString() {
			return "Padre [nombre=" + nombre + ", apellido=" + apellido + ", edad=" + edad + ", genero=" + genero
					+ ", nacionalidad=" + nacionalidad + "]";
		}
		
		public void trabajar() {
			System.out.println("Trabajo de 4 a 5");
		}
}
