package com.mx.Television;

import java.util.ArrayList;
import java.util.List;

public class Implementacion implements IMetodos {

	//declaracion de una lista
	List<Television> lista = new ArrayList<Television>();
	
	@Override
	public void create(Television television) {
		lista.add(television);
		
	}

	@Override
	public void read() {
		System.out.println(lista);
		
	}

	@Override
	public void update(int indice, Television television) {
		lista.set(indice, television);
		
	}

	@Override
	public void delete(int indice) {
		lista.remove(indice);
		
	}

	@Override
	public Television find(int indice) {
		// TODO Auto-generated method stub
		return lista.get(indice);
	}
	
	public void contar() {
		System.out.println("Existen "+ lista.size()+ " televisores en la lista");
	}

}
