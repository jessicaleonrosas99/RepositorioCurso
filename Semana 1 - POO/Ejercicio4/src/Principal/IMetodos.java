package Principal;

public interface IMetodos { //superclase Object

	public void create(Object key, Object value); //estoy creando un objeto nuevo
	public void read();
	public void update(Object key, Object value);
	public void delete(Object value);
	public Object find(Object key);
}
