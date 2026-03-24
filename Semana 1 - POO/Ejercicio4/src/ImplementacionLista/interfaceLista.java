package ImplementacionLista;

public interface interfaceLista {
	
	public void create(Object object);
	public void read();
	public void update(int index, Object object);
	public void delete(int index);
	public Object find(int index);
	
}
