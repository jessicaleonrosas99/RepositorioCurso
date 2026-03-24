package Entidades;

public class PickUp extends Vehiculo{

	private String capacidadCarga;
	
	public String mostrarDatos() {
		return "Automovil:\n " + "Marca: " + this.marca + "\nsubMarca"+ this.subMarca + 
				"\nModelo: " + this.modelo + "\nCapacidad de carga: " + this.capacidadCarga;
		
	}

	public PickUp() {

	}

	public PickUp(String marca, String subMarca, String modelo, String capacidadCarga) {
		super(marca, subMarca, modelo);
		this.capacidadCarga = capacidadCarga;
	}

	public String getCapacidadCarga() {
		return capacidadCarga;
	}

	public void setCapacidadCarga(String capacidadCarga) {
		this.capacidadCarga = capacidadCarga;
	}

	@Override
	public String toString() {
		return "PickUp [marca=" + marca + ", subMarca=" + subMarca + ", modelo=" + modelo + ", capacidadCarga="
				+ capacidadCarga + "]";
	}
	
	
}
