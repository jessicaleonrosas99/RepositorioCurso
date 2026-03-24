package com.mx.Serie;

public class Videojuego implements IEntregable{
	private String titulo;
	private int horasestimadas = 10;
	private boolean entregado = false;
	private String genero;
	private String compania;
	
	//Constructor por defecto
	public Videojuego() {
		super();
	}

	//Constructor con el titulo y horas estimadas
	public Videojuego(String titulo, int horasestimadas) {
		super();
		this.titulo = titulo;
		this.horasestimadas = horasestimadas;
	}

	//Constructor con todos los atributos, excepto entregado
	public Videojuego(String titulo, int horasestimadas, String genero, String compania) {
		super();
		this.titulo = titulo;
		this.horasestimadas = horasestimadas;
		this.genero = genero;
		this.compania = compania;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public int getHorasestimadas() {
		return horasestimadas;
	}

	public void setHorasestimadas(int horasestimadas) {
		this.horasestimadas = horasestimadas;
	}

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}

	public String getCompania() {
		return compania;
	}

	public void setCompania(String compania) {
		this.compania = compania;
	}

	@Override
	public String toString() {
		return "Videojuego [titulo=" + titulo + ", horasestimadas=" + horasestimadas + ", entregado=" + entregado
				+ ", genero=" + genero + ", compania=" + compania + "]";
	}

	@Override
	public void entregar() {
		entregado=true;
		
	}

	@Override
	public void devolver() {
		entregado=false;
		
	}

	@Override
	public boolean isEntregado() {
		return entregado;
	}

	@Override
	public int compareTo(Object a) {
		Videojuego otroVideojuego = (Videojuego) a; // Casting

		//se comparan videojuegos por horas estimadas
        if (this.horasestimadas > otroVideojuego.horasestimadas) {
            return 1;
        } else if (this.horasestimadas < otroVideojuego.horasestimadas) {
            return -1;
        } else {
            return 0;
        }
	}
	
}
