package com.mx.Television;

public interface IMetodos {

	public void create(Television television);
	public void read();
	public void update(int indice, Television television);
	public void delete(int indice);
	public Television find(int indice);
}
