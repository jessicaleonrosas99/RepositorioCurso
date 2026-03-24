package Entidades;

public class Turismo extends Vehiculo{

	private String noAsientos;
	
	public String mostrarDatos() {
		return "Automovil:\n " + "Marca: " + this.marca + "\nsubMarca"+ this.subMarca + 
				"\nModelo: " + this.modelo + "\nNumero de asientos: " + this.noAsientos;
		
	}

	public Turismo() {

	}

	public Turismo(String marca, String subMarca, String modelo, String noAsientos) {
		super(marca, subMarca, modelo);
		this.noAsientos = noAsientos;
	}

	public String getNoAsientos() {
		return noAsientos;
	}

	public void setNoAsientos(String noAsientos) {
		this.noAsientos = noAsientos;
	}

	@Override
	public String toString() {
		return "Turismo [marca=" + marca + ", subMarca=" + subMarca + ", modelo=" + modelo + ", noAsientos="
				+ noAsientos + "]";
	}
	
	
}
