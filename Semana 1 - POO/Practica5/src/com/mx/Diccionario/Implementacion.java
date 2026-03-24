package com.mx.Diccionario;

import java.util.HashMap;

public class Implementacion implements IMetodos{
	
	HashMap<String, String> hash = new HashMap<String, String>(); //string, string porque la palabra en ingles es texto y la traduccion igual

	@Override
	public void create(String ingles, String espanol) {
		hash.put(ingles, espanol);
		
	}

	@Override
	public void read() {
		System.out.println(hash);
		
	}

	@Override
	public void update(String ingles, String espanol) {
		hash.put(ingles, espanol);
		
	}

	@Override
	public void delete(String ingles) {
		hash.remove(ingles);
		
	}

	@Override
	public String find(String ingles) {
		return hash.get(ingles);
	}

}
