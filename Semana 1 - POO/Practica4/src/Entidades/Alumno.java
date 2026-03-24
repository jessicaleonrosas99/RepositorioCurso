package Entidades;

public class Alumno {
	private int matricula;
	private String nombre;
	private String escuela;
	private int edad;
	private long telefono;
	
	public Alumno() {
		
	}

	public Alumno(int matricula, String nombre, String escuela, int edad, long telefono) {
		super();
		this.matricula = matricula;
		this.nombre = nombre;
		this.escuela = escuela;
		this.edad = edad;
		this.telefono = telefono;
	}

	public int getMatricula() {
		return matricula;
	}

	public void setMatricula(int matricula) {
		this.matricula = matricula;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getEscuela() {
		return escuela;
	}

	public void setEscuela(String escuela) {
		this.escuela = escuela;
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
		return "Alumno [matricula=" + matricula + ", nombre=" + nombre + ", escuela=" + escuela + ", edad=" + edad
				+ ", telefono=" + telefono + "]";
	}
	
	
	
}
