package Implementacion;

import java.util.ArrayList;
import java.util.List;

import Principal.IMetodos;

public class ImplementacionGenerica implements IMetodos {

	//declaracion de una lista
	List<Object> lista = new ArrayList<>();
	
	@Override
	public void create(Object key, Object value) {
		lista.add(value);
	}

	@Override
	public void read() {
		System.out.println(lista);
		
	}

	@Override
	public void update(Object key, Object value) {
		
		lista.set(lista.indexOf(key),value); //lista.indexOf(key): Busca la posición del objeto, lista.set(indice, value)
		//remplaza el elemento en esa posicion
	}

	@Override
	public void delete(Object value) {
		lista.remove(value);
		
	}

	@Override
	public Object find(Object key) {
		return lista.get(lista.indexOf(key)); //indexOf(key): busca la posicion y get(indice): devuelve el objeto
	}

}
