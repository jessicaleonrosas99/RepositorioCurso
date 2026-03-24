package Entidades;

public class Juguete {
	
	private Long sku; //clave
	private String nombre;
	private String fabricante;
	private double precio;
	private String edad;
	
	public Juguete() {
		
	}

	public Juguete(Long sku, String nombre, String fabricante, double precio, String edad) {
		super();
		this.sku = sku;
		this.nombre = nombre;
		this.fabricante = fabricante;
		this.precio = precio;
		this.edad = edad;
	}

	public Long getSku() {
		return sku;
	}

	public void setSku(Long sku) {
		this.sku = sku;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getFabricante() {
		return fabricante;
	}

	public void setFabricante(String fabricante) {
		this.fabricante = fabricante;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public String getEdad() {
		return edad;
	}

	public void setEdad(String edad) {
		this.edad = edad;
	}

	@Override
	public String toString() {
		return "Juguete [sku=" + sku + ", nombre=" + nombre + ", fabricante=" + fabricante + ", precio=" + precio
				+ ", edad=" + edad + "]";
	}
	
	
}
