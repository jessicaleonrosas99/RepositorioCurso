package com.mx.Celulares;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		// metodo que nos permite ejecutar el programa, y nos permite visualizar
		//una consola acciones que indiquemos
		//es una estructura que nos va a permitir mandar a ejecutar el programa

		//instanciar, crear un objeto con la clase que define el objeto
		//llamamos al constructor parametrizados con la palabra reservada new y poder
		//definir mi objeto, y automaticamente cel1, puede usar todos los metodos
		//declarados en la clase de Celular, Ctrl espacio lo genera para autocompletar el constructor
		Celular cel1 = new Celular("Huawei", "P30", "12345", "Negro", 1500.50);
		Celular cel2 = new Celular("Oppo", "Find X9 Pro", "65468485445" , "blanco", 30000d);
		Celular cel3 = new Celular("Motorola", "Edge 40 Pro", "17209876", "Negro", 11657.34);
		Celular cel4 = new Celular("Motorola","Razr","5856548585","Azul",24500.25);
		Celular cel5 = new Celular("Apple", "12 Pro Max", "3242332", "morado", 43424.00);
		Celular cel6= new Celular("Google", "Pixel 10","2158458484", "negro", 10000);
		
		//creacion de una lista: Es una estructura de datos ordenada.
		/*sintaxis: List<Objeto> nombreLista = new ArrayList<Objeto>();
		* List -> es una biblioteca de java.util
		* <> -> operador diamante
		* <objeto> se define sobre que objeto sera la lista
		* nombreLista-> es el nombre de la lista y es generado por el programafot
		* new -> es una palabra reservada que llama a un constructor
		* ArrayList -> es el tipo de arreglo que vamos a utilizar para la lista,
		* lista y me ofrece metodos como add, remove, set, get
		* */
		List<Celular> lista = new ArrayList<Celular>();
		//java.util, en java se conoce como operador diamante
		
		//crear un objeto auxiliar
		Celular celu= null; //al ser nulo, cuando lo ocupe, podra tener el valor
		//que yo le indique
		
		//agregar elementos a la lista
		lista.add(cel1);
		lista.add(cel2);
		lista.add(cel3);
		lista.add(cel4);
		lista.add(cel5);
		lista.add(cel6);
		
		/*imprimir la informacion de la lista o mostrar
		System.out.println(lista); //syso
		
		//buscar un elemento especifico en la lista
		System.out.println("BUSQUEDA");
		celu = lista.get(0); //las listas se manejan por indices y empiezan en la posicion 0
		System.out.println("Este es el objeto encontrado\n" + celu);
		
		//editar, es como busqueda
		System.out.println("EDITAR");
		celu = lista.get(1);
		celu.setColor("Amazul");
		celu.setPrecio(1);
		System.out.println("Objeto editado\n" + celu);
		
		//eliminar
		System.out.println("ELIMINAR");
		lista.remove(5);
		System.out.println("lista actualizada\n" + lista);
		
		//limpiar la lista
		lista.clear();
		//validar si esta vacia
		if(lista.isEmpty()) {
			System.out.println("Esta lista esta vacia");
		}else {
			System.out.println("Esta es lista\n" + lista);
		}*/
		
		//CREAR UN MENU INTERACTIVO PARA MANIPULAR LA LISTA DESDE CONSOLA
		
		Scanner scan = null; //se utiliza para leer la entrada del usuario
		
		int menuPrincipal=0, menuSecundario=0, indice=0; 
		//Los menus son variables que almacenaran opciones
		//indice va a simular el indice de un objeto
		
		//variables locales: para poder representar los atributos de mi clase objeto y poder crear los objetos
		//desde consola
		String marca, modelo, imei, color;
		double precio;
		
		/*Ciclo do-while: En java es una estructura que permite ejecutar el bloque por lo menos una vez y este
		 * continue su ejecucion hasta cumplir la condicion*/
		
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
			menuPrincipal = scan.nextInt(); //es para especificar el tipo de dato, cuando entra un 1 debe saber interpretar el valor entero por decir
			
			/*Metodo switch o metodo case: Es una estructura de control de flujo que nos permite ejecutar diferentes bloques de codigo basados en el valor de una expresion, tambien es conocido por
			 * metodo case, porque dentro del switch se utilizan para manejar diferentes casos
			 * de una posible expresion*/
			switch(menuPrincipal) {
			case 1:
				System.out.println("----1.- AGREGAR----");
				System.out.println("Escribe la marca del celular");
				scan = new Scanner(System.in);
				marca = scan.nextLine();
				
				System.out.println("Escribe el modelo del celular");
				scan = new Scanner(System.in);
				modelo = scan.nextLine();
				
				System.out.println("Escribe el imei del celular");
				scan = new Scanner(System.in);
				imei = scan.nextLine();
				
				System.out.println("Escribe el color del celular");
				scan = new Scanner(System.in);
				color = scan.nextLine();
				
				System.out.println("Escribe el precio del celular");
				scan = new Scanner(System.in);
				precio = scan.nextDouble();
				
				//instancias para crear el objeto
				celu = new Celular(marca, modelo, imei, color, precio);
				
				//guardar Celular
				lista.add(celu);
				System.out.println("Celular guardado con exito");
				break; //rompemos el case para continuar con el bloque y que no genere bug
			case 2:
				System.out.println("----2.- Mostrar----");
				System.out.println(lista);
				break;
			case 3:
				System.out.println("----3.- Editar----");
				System.out.println("Ingresa el indice que desee editar");
				scan = new Scanner(System.in);
				indice = scan.nextInt();
				
				celu = lista.get(indice);
				System.out.println(celu);
				do {
					System.out.println("---MENU - EDITAR---");
					System.out.println("1.- EDITAR MARCA");
					System.out.println("2.- EDITAR MODELO");
					System.out.println("3.- EDITAR IMEI");
					System.out.println("4.- EDITAR COLOR");
					System.out.println("5.- EDITAR PRECIO");
					System.out.println("6.- REGRESAR AL MENU PRINCIPAL");
					System.out.println("---ELIGE UNA OPCION DENTRO DEL MENU---");
					scan = new Scanner(System.in);
					menuSecundario = scan.nextInt();
					
					switch(menuSecundario) {
					case 1:
						System.out.println("Escribe la nueva marca");
						scan = new Scanner(System.in);
						marca = scan.nextLine(); 
						celu.setMarca(marca);
						System.out.println("Edicion exitosa");
						break;
					case 2:
						System.out.println("Escribe el nuevo modelo");
						scan = new Scanner(System.in); //inicializamos el scanner para limpiar el buffer
						modelo = scan.nextLine(); //representa el modelo
						celu.setModelo(modelo); //va a cambiar el objeto buscado en este caso modelo
						System.out.println("Edición exitosa");
						break;
					case 3:
						System.out.println("Escribe el nuevo imei");
						scan = new Scanner(System.in);
						imei = scan.nextLine();
						celu.setImei(imei);
						System.out.println("Edicion exitosa");
						break;
					case 4:
						System.out.println("Escribe el nuevo color");
						scan = new Scanner(System.in);
						color = scan.nextLine();
						celu.setColor(color);
						System.out.println("Edicion exitosa");
						break;
					case 5:
						System.out.println("Escribe el precio");
						scan = new Scanner(System.in);
						precio = scan.nextDouble();
						celu.setPrecio(precio);
						System.out.println("Edicion exitosa");
						break;
					case 6:
						System.out.println("Regresando el menu principal, vuelve pronto!");
						break;
					default:
						System.out.println("Indice fuera de rango, intenta con un numero del 1 al 7");
						break;
					}
					
				}while(menuSecundario !=6); //cierra do del menu editar
				break;
			case 4:
				//hacemos caso 4
				System.out.println("----4.- Buscar----");
				System.out.println("Indique el indice que desee buscar");
				scan = new Scanner(System.in);
				indice = scan.nextInt();
				celu = lista.get(indice);
				System.out.println("Objeto encontrado\n" + celu);
				break;
			case 5:
				System.out.println("----5.-Eliminar----");
				System.out.println("Indique el indice que desee eliminar");
				scan = new Scanner(System.in);
				indice = scan.nextInt();
				lista.remove(indice);
				System.out.println("Eliminacion exitosa");
				break;
			case 6:
				System.out.println("----6.- Contar----");
				System.out.println("Existen " + lista.size() + " celulares registrados");
				break;
			case 7:
				System.out.println("Saliendo del menu, vuelve pronto!");
				break;
			default:
				System.out.println("Indice fuera de rango, intenta con un numero entre el 1 y 7");
				break;
			}
			
		}while(menuPrincipal != 7);
		
	}

}
