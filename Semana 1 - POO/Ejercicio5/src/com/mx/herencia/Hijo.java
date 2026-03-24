package com.mx.herencia;

public class Hijo extends Padre{

	private String colorOjos;
	private String altura;
	
	public Hijo() {
		
	}

	public Hijo(String nombre, String apellido, int edad, String genero, String nacionalidad, String colorOjos,
			String altura) {
		super(nombre, apellido, edad, genero, nacionalidad);
		this.colorOjos = colorOjos;
		this.altura = altura;
	}

	public String getColorOjos() {
		return colorOjos;
	}

	public void setColorOjos(String colorOjos) {
		this.colorOjos = colorOjos;
	}

	public String getAltura() {
		return altura;
	}

	public void setAltura(String altura) {
		this.altura = altura;
	}

	@Override
	public String toString() {
		return "Hijo [nombre=" + nombre + ", apellido=" + apellido + ", edad=" + edad + ", genero=" + genero
				+ ", nacionalidad=" + nacionalidad + ", colorOjos=" + colorOjos + ", altura=" + altura + "]";
	}
	
}
