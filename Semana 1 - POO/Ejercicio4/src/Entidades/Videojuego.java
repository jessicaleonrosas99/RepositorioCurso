package Entidades;

public class Videojuego {

	private int clave;
	private String nombre;
	private String creadora;
	private String clasificacion;
	
	public Videojuego() {
		
	}

	public Videojuego(int clave, String nombre, String creadora, String clasificacion) {
		super();
		this.clave = clave;
		this.nombre = nombre;
		this.creadora = creadora;
		this.clasificacion = clasificacion;
	}

	public int getClave() {
		return clave;
	}

	public void setClave(int clave) {
		this.clave = clave;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getCreadora() {
		return creadora;
	}

	public void setCreadora(String creadora) {
		this.creadora = creadora;
	}

	public String getClasificacion() {
		return clasificacion;
	}

	public void setClasificacion(String clasificacion) {
		this.clasificacion = clasificacion;
	}

	@Override
	public String toString() {
		return "Videojuego [clave=" + clave + ", nombre=" + nombre + ", creadora=" + creadora + ", clasificacion="
				+ clasificacion + "]";
	}
	
}
