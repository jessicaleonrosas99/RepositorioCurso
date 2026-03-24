package com.mx.Empleado;

public interface IMetodos {
	
	public void create(Empleado empleado);
	public void read();
	public void update(Empleado empleado);
	public void delete(Empleado empleado);
	public Empleado find(Empleado empleado);
	
}
