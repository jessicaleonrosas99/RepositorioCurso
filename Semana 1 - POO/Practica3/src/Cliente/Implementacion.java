package Cliente;

import java.util.HashMap;

public class Implementacion implements IMetodos{

	//Declaracion de HashMap como estructura de datos
	HashMap<Integer, Cliente> hash = new HashMap<Integer, Cliente>();
	@Override
	public void create(Cliente cliente) {
		hash.put(cliente.getNoCliente(), cliente);
		
	}

	@Override
	public void read() {
		System.out.println(hash);
		
	}

	@Override
	public void update(Cliente cliente) {
		hash.put(cliente.getNoCliente(), cliente);
		
	}

	@Override
	public void delete(Cliente cliente) {
		hash.remove(cliente.getNoCliente());
		
	}

	@Override
	public Cliente find(Cliente cliente) {
		
		return hash.get(cliente.getNoCliente());
	}
	
	//metodo personalizado contar
	public void cound() {
		System.out.println("Existen "+hash.size()+ " clientes regristrados");
	}

}
