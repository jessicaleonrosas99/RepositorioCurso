package com.mx.Computadora;
//para realizar la implementacion de un interface java se usa la palabra reservada implements seguido del
//nombre de la interface a implementar

import java.util.ArrayList;
import java.util.List;

public class Implementacion implements IMetodos {
	//declaracion de una lista
	List<Computadora> lista = new ArrayList<Computadora>();

	@Override //anotacion que indica que estamos realizando una sobreescritura de metodo, o sea cambiando
	//el comportamiento inicial del metodo 
	public void create(Computadora computadora) {
		lista.add(computadora);
		
	}

	@Override
	public void read() {
		System.out.println(lista);
		
	}

	@Override
	public void update(int indice, Computadora computadora) {
		lista.set(indice, computadora);
		
	}

	@Override
	public void delete(int indice) {
		lista.remove(indice);
		
	}

	@Override
	public Computadora find(int indice) {
		
		return lista.get(indice);
	}
	
	//metodo personalizado contar
	public void contar() {
		System.out.println("Existen "+ lista.size() + " compus en la lista");
	}
}
