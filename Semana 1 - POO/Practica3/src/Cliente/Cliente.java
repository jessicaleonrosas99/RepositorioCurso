package Cliente;

public class Cliente {

	private int noCliente;
	private String nombre;
	private String apellido;
	private int edad;
	private long telefono;

	public Cliente() {
		
	}

	public Cliente(int noCliente, String nombre, String apellido, int edad, long telefono) {
		super();
		this.noCliente = noCliente;
		this.nombre = nombre;
		this.apellido = apellido;
		this.edad = edad;
		this.telefono = telefono;
	}
	
	//Sobrecarga de constructores
	public Cliente(int noCliente) {
		this.noCliente = noCliente;
	}
	
	public int getNoCliente() {
		return noCliente;
	}

	public void setNoCliente(int noCliente) {
		this.noCliente = noCliente;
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

	public long getTelefono() {
		return telefono;
	}

	public void setTelefono(long telefono) {
		this.telefono = telefono;
	}

	@Override
	public String toString() {
		return "Cliente [noCliente=" + noCliente + ", nombre=" + nombre + ", apellido=" + apellido + ", edad=" + edad
				+ ", telefono=" + telefono + "]";
	}
	
}
