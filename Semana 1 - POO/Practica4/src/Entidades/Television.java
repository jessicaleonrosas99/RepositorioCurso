package Entidades;

public class Television {
	private Long sku;
	private String marca;
	private String modelo;
	private int pulgadas;
	private int resolucion;
	private double precio;
	
	public Television() {

	}

	public Television(Long sku, String marca, String modelo, int pulgadas, int resolucion, double precio) {
		super();
		this.sku = sku;
		this.marca = marca;
		this.modelo = modelo;
		this.pulgadas = pulgadas;
		this.resolucion = resolucion;
		this.precio = precio;
	}

	public Long getSku() {
		return sku;
	}

	public void setSku(Long sku) {
		this.sku = sku;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public int getPulgadas() {
		return pulgadas;
	}

	public void setPulgadas(int pulgadas) {
		this.pulgadas = pulgadas;
	}

	public int getResolucion() {
		return resolucion;
	}

	public void setResolucion(int resolucion) {
		this.resolucion = resolucion;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	@Override
	public String toString() {
		return "Television [sku=" + sku + ", marca=" + marca + ", modelo=" + modelo + ", pulgadas=" + pulgadas
				+ ", resolucion=" + resolucion + ", precio=" + precio + "]";
	}
	
}
