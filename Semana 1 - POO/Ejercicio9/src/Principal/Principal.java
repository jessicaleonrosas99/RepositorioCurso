package Principal;

import java.util.ArrayList;
import java.util.List;

import Entidad.Alumno;

public class Principal {

	public static void main(String[] args) {
		List<Alumno> lista = new ArrayList<Alumno>();
		
		//agregar alumnos a la lista
		lista.add(new Alumno(102345, "Ana", "Lopez", "Ramirez", 22, "Ing. Sistemas", "UNAM"));
		lista.add(new Alumno(298765, "Carlos", "Hernandez", "Torres", 20, "Lic. Derecho", "IPN"));
		lista.add(new Alumno(334455, "Sofia", "Martinez", "Vazquez", 23, "Arquitectura", "Tec de Monterrey"));
		lista.add(new Alumno(556677, "Luis", "Garcia", "Perez", 19, "Lic. Psicologia", "UANL"));
		lista.add(new Alumno(778899, "Elena", "Rodriguez", "Soto", 21, "Lic. Administración", "IBERO"));
		lista.add(new Alumno(112233, "Jorge", "Ruiz", "Castillo", 24, "Ing. Industrial", "BUAP"));
		lista.add(new Alumno(998877, "Daniela", "Morales", "Flores", 20, "Lic. Nutricion", "UDLAP"));

		//sintaxis de una funcion lambda(funciones de flecha)
		//(arg1) -> {cuerpo}
		//(tipo1,tipo1,arg1)->{cuerpo}
		
		//Imprimir los nombres de los alumnos
		lista.forEach((alu) ->{
			System.out.println("Nombre del alumno: " + alu.getNombre()+ " " + alu.getaPaterno());
		});
		
		//imprimir el detalle de los alumnos con filtros
		
		//Streams son como una tuberia de agua, el agua fluye por la tuberia y se transforma
		//Streams: "flujo de datos"
		//3 partes principales:
		//1. fuente: de donde vienen los datos(lista, array, etc)
		//2.operaciones: lo que hacemos con los datos(filtrarlos, transformalos)
		//3.Terminal: el resultado final(cuando mandamos a imprimir el resultado)
		
		System.out.println("-----Detalle de alumno");
		lista.stream()
			.filter(alu -> alu.getUniversidad().equalsIgnoreCase("buap"))
			.forEach(alumno -> System.out.println("Nombre: " + alumno.getNombre() + " " + alumno.getaPaterno()
				+ " estudia " + alumno.getCarrera()+ " en la universidad " + alumno.getUniversidad()));
		
		//expresion lambda con interfaces funcionales, ahorramos codigo de la interface
		//ISaludo mensaje = (saludo, despedida) -> saludo + " y " + despedida;
		
		//System.out.println(mensaje.saludar("Hola con expresiones Lambda", "Hasta luego!"));
		
		//Filtrar alumnos mayores de 22 años
		System.out.println("----- Mayores de 22 años -----");

		lista.stream()                          // 1. Fuente de datos
		     .filter(alu -> alu.getEdad() > 22) // 2. Filtra los que cumplen la condición
		     .forEach(System.out::println);     // 3. Imprime el resultado
		
		//Filtrar alumnos cuyo nombre comienza con "A"
		System.out.println("----- Nombre empieza con A -----");

		lista.stream()
		     .filter(alu -> alu.getNombre().startsWith("A")) //startsWith("A") verifica si el nombre empieza con esa letra.
		     .forEach(System.out::println); //Solo los que cumplen pasan al forEach().
		
		//3. Ordenar alumnos por nombre (A-Z)
		System.out.println("----- Ordenados por nombre -----");

		lista.stream()
		     .sorted((a1, a2) -> a1.getNombre().compareTo(a2.getNombre())) //sorted() ordena los elementos. (a1, a2) son dos alumnos que se comparan.
		     .forEach(System.out::println); //compara alfabéticamente los nombres.
		
		//4.contar los alumnos de la carrera de medicina
		System.out.println("Alumnos de la carrera de medicina");
		long cantidad = lista.stream()
		        .filter(alu -> alu.getCarrera().contains("Medicina")) //filter() deja pasar solo los de esa carrera.
		        .count(); //count() es operación terminal.

		System.out.println("Cantidad: " + cantidad);
		
		//5. Mapear nombres a mayúsculas
		System.out.println("----- Nombres en mayúsculas -----");
		lista.stream()
	     .map(alu -> alu.getNombre().toUpperCase()) //transforma los datos, convierte cada nombre en mayusculas, 
	     .forEach(System.out::println);
		
		//6. Calcular promedio de edades
		double promedio = lista.stream()
		        .mapToInt(Alumno::getEdad) //convierte el stream en un IntStream.
		        .average() //calcula el promedio
		        .orElse(0.0); //devuelve 0 si la lista esta vacia

		System.out.println("Promedio de edad: " + promedio);
	}

}
