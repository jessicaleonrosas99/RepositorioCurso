package com.mx.Alumnos;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		
		//Instancias
		Alumno alum1 = new Alumno("Jessica", "CUH", 18, 5453, 7713910643L);
		Alumno alum2 = new Alumno("Jose", "CUH", 20, 5454, 77135678320L);
		Alumno alum3 = new Alumno("Sam", "CUH", 21, 3221, 7716754321L);
		
		//Creacion de una lista
		List<Alumno> lista = new ArrayList<Alumno>();
		
		//Objeto auxiliar
		Alumno alumn = null;
	
		//Agregar elementos a la lista
		lista.add(alum1);
		lista.add(alum2);
		lista.add(alum3);
		
		/*
		//Imprimir
		System.out.println(lista);
		
		//METODOS
		//BUSCAR
		System.out.println("BUSQUEDA");
		alumn = lista.get(0);
		System.out.println("Este es el alumno encontrado\n" + alumn);
		
		//EDITAR
		System.out.println("EDITAR");
		alumn = lista.get(1);
		alumn.setEdad(19);
		alumn.setMatricula(1111);
		System.out.println("Alumno editado\n" + alumn);
		
		//ELIMINAR
		System.out.println("ELIMINAR");
		lista.remove(1);
		System.out.println("lista actualizada\n" + lista);
		
		//LIMPIAR LA LISTA
		lista.clear();
		if(lista.isEmpty()) {
			System.out.println("Esta lista esta vacia");
		}else {
			System.out.println("Esta es lista\n" + lista);
		}
		*/
		
		//MENU INTERATIVO
		Scanner scan = null; //se utiliza para leer la entrada del usuario
		
		int menuPrincipal=0, menuSecundario=0, indice=0;
		
		//variables locales
		String nombre, escuela;
		int edad, matricula;
		long telefono;
		
		do {
				System.out.println("-----M E N U-----");
				System.out.println("1.- AGREGAR");
				System.out.println("2.- MOSTRAR");
				System.out.println("3.- EDITAR");
				System.out.println("4.- BUSCAR");
				System.out.println("5.- ELIMINAR");
				System.out.println("6.- CONTAR");
				System.out.println("7.- SALIR");
				System.out.println("ELIGE UNA OPCION EN EL MENU");
				scan = new Scanner(System.in);
				menuPrincipal = scan.nextInt();
				
				switch(menuPrincipal) {
				case 1:
					System.out.println("----1.- AGREGAR----");
					System.out.println("Escribe tu nombre");
					scan = new Scanner(System.in);
					nombre = scan.nextLine();
					
					System.out.println("Escribe tu escuela");
					scan = new Scanner(System.in);
					escuela = scan.nextLine();
					
					System.out.println("Escribe tu edad");
					scan = new Scanner(System.in);
					edad = scan.nextInt();
					
					System.out.println("Escribe tu matricula");
					scan = new Scanner(System.in);
					matricula = scan.nextInt();
					
					System.out.println("Escribe tu telefono");
					scan = new Scanner(System.in);
					telefono = scan.nextLong();
					
					//instancias para crear el objeto
					alumn = new Alumno(nombre, escuela, edad, matricula, telefono);
					
					//guardar Alumno
					lista.add(alumn);
					System.out.println("Alumno guardado con exito");
					break;
				case 2:
					System.out.println("----2.- Mostrar----");
					System.out.println(lista);
					break;
				case 3:
					System.out.println("----3.- Editar----");
					System.out.println("Ingresa el indice que desee editar");
					scan = new Scanner(System.in);
					indice = scan.nextInt();
					
					alumn = lista.get(indice);
					System.out.println(alumn);
					do {
						System.out.println("---MENU - EDITAR---");
						System.out.println("1.- EDITAR NOMBRE");
						System.out.println("2.- EDITAR ESCUELA");
						System.out.println("3.- EDITAR EDAD");
						System.out.println("4.- EDITAR MATRICULA");
						System.out.println("5.- EDITAR TELEFONO");
						System.out.println("6.- REGRESAR AL MENU PRINCIPAL");
						System.out.println("---ELIGE UNA OPCION DENTRO DEL MENU---");
						scan = new Scanner(System.in);
						menuSecundario = scan.nextInt();
						
						switch(menuSecundario) {
						case 1:
							System.out.println("Escribe el nuevo nombre");
							scan = new Scanner(System.in);
							nombre = scan.nextLine();
							alumn.setNombre(nombre);
							System.out.println("Edición exitosa");
							break;
						case 2:
							System.out.println("Escribe la nueva escuela");
							scan = new Scanner(System.in);
							escuela = scan.nextLine();
							alumn.setEscuela(escuela);
							System.out.println("Edición exitosa");
							break;
						case 3:
							System.out.println("Escribe la nueva edad");
							scan = new Scanner(System.in);
							edad = scan.nextInt();
							alumn.setEdad(edad);
							System.out.println("Edición exitosa");
							break;
						case 4:
							System.out.println("Escibe la nueva matricula");
							scan = new Scanner(System.in);
							matricula = scan.nextInt();
							alumn.setMatricula(matricula);
							System.out.println("Edición exitosa");
							break;
						case 5:
							System.out.println("Escribe el nuevo telefono");
							scan = new Scanner(System.in);
							telefono = scan.nextLong();
							alumn.setTelefono(telefono);
							System.out.println("Edición exitosa");
							break;
						case 6:
							System.out.println("Regresando el menu principal, vuelve pronto!");
							break;
						default:
							System.out.println("Indice fuera de rango, intenta con un numero del 1 al 7");
							break;
						}
					}while(menuSecundario !=6);
					break;
				case 4:
					System.out.println("----4.- Buscar por nombre----");
					System.out.println("Escribe el nombre del alumno:");
					scan = new Scanner(System.in);
					//Objeto scanner, guarda lo que escribo en la variable nombre
					nombre = scan.nextLine();
					
					//Creamos una variable para cuando no es encontrado el alumno
					boolean encontrado = false;
					
					//Recorremos una lista con el for, empieza desde la posición 0, revisa en toda la lista si hay un nombre igual al que ingresamos
					//lista.size es el tamaño de la lista
					for(int i=0; i<lista.size(); i++) {
						if(lista.get(i).getNombre().equalsIgnoreCase(nombre)) { //lista.get(i) → obtiene el alumno en esa posición, .getNombre() → obtiene su nombre, equalsIgnoreCase(nombre) → compara sin importar mayúsculas
							System.out.println("Alumno encontrado:\n"); //si el nombre coincide entra al if
							System.out.println(lista.get(i)); //imprime al alumno en esa posición
							encontrado = true;
						}
					}
					
					if(encontrado == false) { //si es false significa que no entro al if, bandera
						System.out.println("No se encontro el alumno");
					}
					
					break;
				case 5:
					System.out.println("----5.-Eliminar por nombre----");
					System.out.println("Indique el nombre que desee eliminar");
					scan = new Scanner(System.in);
					nombre = scan.nextLine();
					
					boolean eliminado=false;
					
					for(int i=0;i<lista.size(); i++) {
						if(lista.get(i).getNombre().equalsIgnoreCase(nombre)) {
							lista.remove(i);
							System.out.println("Alumno eliminado");
							eliminado = true;
						}
					}
					
					if(eliminado == false) {
						System.out.println("No se encontro ningun alumno con ese nombre");
					}
					break;
				case 6:
					System.out.println("----6.- Contar----");
					System.out.println("Existen " + lista.size() + " alumnos registrados");
					break;
				case 7:
					System.out.println("Saliendo del menu, vuelve pronto!");
					break;
				default:
					System.out.println("Indice fuera de rango, intenta con un numero entre el 1 y 7");
					break;
				}
				
			}while(menuPrincipal !=7);

	}

}
