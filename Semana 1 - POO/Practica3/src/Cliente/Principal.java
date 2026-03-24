package Cliente;

public class Principal {

	public static void main(String[] args) {
		//instanciar cliente
		Cliente cli1 = new Cliente(1,"Jessica","Leon", 26, 7713910643L);
		Cliente cli2 = new Cliente(2,"Samantha","Gutierrez", 27, 771334243L);
		Cliente cli3 = new Cliente(3,"Juan","Tolentino", 19, 77137464643L);
		Cliente cli4 = new Cliente(4,"Maricela","Rosas", 29, 7713913423L);
		Cliente cli5 = new Cliente(5,"Lizeth","Guzman", 25, 771392323L);

		//instanciar implementacion
		Implementacion imp = new Implementacion();
		
		//objeto auxiliar
		Cliente auxC = null;
		
		//crear
		imp.create(cli1);
		imp.create(cli2);
		imp.create(cli3);
		imp.create(cli4);
		imp.create(cli5);
		
		//leer
		imp.read();
		
		//buscar
		auxC = new Cliente(1);
		auxC = imp.find(auxC);
		System.out.println("Objeto encontrado\n"+ auxC);
		
		//editar
		auxC = new Cliente(2);
		auxC = imp.find(auxC);
		auxC.setEdad(30);
		auxC.setApellido("Gayosso");
		imp.update(auxC);
		System.out.println("Edicion exitosa\n" + auxC);
		
		//eliminar
		auxC = new Cliente(1);
		imp.delete(auxC);
		System.out.println("Lista actualizada");
		imp.read();
		
		//contar
		imp.cound();
	}

}
