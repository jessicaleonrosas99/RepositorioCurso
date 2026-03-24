package com.mx.Computadora;

public interface IMetodos {

	//es una plantilla que contiene un grupo de metodos abtractos que
	//seran implementados por una o mas clases
	
	public void create(Computadora computadora); //metodo abstracto
	public void read();
	public void update(int indice, Computadora computadora);
	public void delete(int indice);
	public Computadora find(int indice); //el mismo metodo de set te pide el indice
	
	
}
