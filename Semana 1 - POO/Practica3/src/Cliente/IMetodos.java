package Cliente;

public interface IMetodos {
	
	public void create(Cliente cliente);
	public void read();
	public void update(Cliente cliente);
	public void delete(Cliente cliente);
	public Cliente find(Cliente cliente);
}
