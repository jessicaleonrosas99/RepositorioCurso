package Entidades;

public class Deportivo extends Vehiculo {
	private String noCilindros;
	
	public String mostrarDatos() {
		return "Automovil:\n " + "Marca: " + this.marca + "\nsubMarca"+ this.subMarca + 
				"\nModelo: " + this.modelo + "\nNumero de cilindros: " + this.noCilindros;
	}
	public Deportivo() {

	}
	public Deportivo(String marca, String subMarca, String modelo, String noCilindros) {
		super(marca, subMarca, modelo);
		this.noCilindros = noCilindros;
	}
	public String getNoCilindros() {
		return noCilindros;
	}
	public void setNoCilindros(String noCilindros) {
		this.noCilindros = noCilindros;
	}
	@Override
	public String toString() {
		return "Deportivo [marca=" + marca + ", subMarca=" + subMarca + ", modelo=" + modelo + ", noCilindros="
				+ noCilindros + "]";
	}
	
	
}
