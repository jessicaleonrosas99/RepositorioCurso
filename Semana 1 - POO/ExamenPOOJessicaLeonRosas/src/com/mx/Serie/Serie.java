package com.mx.Serie;

public class Serie implements IEntregable{

	private String titulo;
	private int	numerodetemporadas = 3;
	private boolean entregado = false;
	private String genero;
	private String creador;
	
	//Constructor por defecto
	public Serie() {
	
	}
	
	//Constructor con titulo y creador
	public Serie(String titulo, String creador) {
		super();
		this.titulo = titulo;
		this.creador = creador;
	}
	
	//Constructor con todos excepto entregado
	public Serie(String titulo, int numerodetemporadas, String genero, String creador) {
		super();
		this.titulo = titulo;
		this.numerodetemporadas = numerodetemporadas;
		this.genero = genero;
		this.creador = creador;
	}
	
	
	public String getTitulo() {
		return titulo;
	}
	
	
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	
	
	public int getNumerodetemporadas() {
		return numerodetemporadas;
	}
	
	
	public void setNumerodetemporadas(int numerodetemporadas) {
		this.numerodetemporadas = numerodetemporadas;
	}
	
	
	public String getGenero() {
		return genero;
	}
	
	
	public void setGenero(String genero) {
		this.genero = genero;
	}
	
	
	public String getCreador() {
		return creador;
	}
	
	
	public void setCreador(String creador) {
		this.creador = creador;
	}
	
	
	@Override
	public String toString() {
		return "Serie [titulo=" + titulo + ", numerodetemporadas=" + numerodetemporadas + ", entregado=" + entregado
				+ ", genero=" + genero + ", creador=" + creador + "]";
	}

	//Metodos de la interfaz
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
	public int compareTo(Object a) { //Recibe un object
		Serie otraSerie = (Serie) a; // Se convierte al tipo correcto usando casting

		//se comparan series por numero de temporadas
        if (this.numerodetemporadas > otraSerie.numerodetemporadas) {
            return 1;
        } else if (this.numerodetemporadas < otraSerie.numerodetemporadas) {
            return -1;
        } else {
            return 0;
        }
	}


}
