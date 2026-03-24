package com.mx.Diccionario;

public interface IMetodos {
	public void create(String ingles, String espanol);

    public void read();

    public void update(String ingles, String espanol);

    public void delete(String ingles);

    public String find(String ingles);
}
