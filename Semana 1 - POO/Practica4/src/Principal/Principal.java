package Principal;


import Entidades.Alumno;
import Entidades.Cliente;
import Implementacion.ImplementacionAlumno;
import Implementacion.ImplementacionCliente;



public class Principal {
	
	public static void main(String[] args) {
		//Instancias
		Alumno alum1 = new Alumno(43,"Jessica", "CUH", 18, 7713910643L);
		Alumno alum2 = new Alumno(43,"Jose", "CUH", 20, 77135678320L);
		Alumno alum3 = new Alumno(32,"Sam", "CUH", 21, 7716754321L);
		
		Cliente cli1 = new Cliente(1,"Jessica","Leon", 26, 7713910643L);
		Cliente cli2 = new Cliente(2,"Samantha","Gutierrez", 27, 771334243L);
		Cliente cli3 = new Cliente(3,"Juan","Tolentino", 19, 77137464643L);
		Cliente cli4 = new Cliente(4,"Maricela","Rosas", 29, 7713913423L);
		Cliente cli5 = new Cliente(5,"Lizeth","Guzman", 25, 771392323L);
		
		//instanciar implementacion
		ImplementacionAlumno impA = new ImplementacionAlumno();
		ImplementacionCliente impC = new ImplementacionCliente();
		
		//objeto auxiliar
		Alumno auxA = null;
		Cliente auxC = null;
		
		//crear
	}

}
