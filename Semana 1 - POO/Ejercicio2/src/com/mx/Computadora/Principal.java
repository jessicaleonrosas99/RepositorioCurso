package com.mx.Computadora;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		//instanciar para crear los objetos
		Computadora compu1 = new Computadora("Dell", "Inspiron", 16, "Intel core i7 8th",10000.20);
		Computadora compu2 = new Computadora("Lenovo", "Thinkpad", 32, "Ryzen7", 25000d);
		Computadora compu3 = new Computadora("hp", "Pavilion", 12, "Intel core i3 ath", 18000.28);
		Computadora compu4 = new Computadora("Lenovo", "Ideapad", 15, "Ryzen 5",18765.30);
		Computadora compu5 = new Computadora("AlienWare", "Aurora 16", 32, "Intel Core i9 12th Gen ", 34000.50);
		
		//instanciar implementación para oder ocuparr sus metodos declarados
		Implementacion imp = new Implementacion();
		
		//objeto auxiliar
		Computadora auxC = null;
		
		//crear
		imp.create(compu1);
		imp.create(compu2);
		imp.create(compu3);
		imp.create(compu4);
		imp.create(compu5);
		
//		//leer
//		imp.read();
//		
//		//buscar
//		System.out.println("----BUSCAR----");
//		auxC = imp.find(1);
//		System.out.println("Objeto encontrado\n " + auxC);
//		
//		//EDITAR
//		System.out.println("----EDITAR----");
//		auxC = imp.find(2);
//		auxC.setMarca("prueba");
//		imp.update(2, compu3);
//		System.out.println("Objeto editado\n" + auxC);
//		
//		//eliminar
//		System.out.println("----ELIMINAR----");
//		imp.delete(0);
//		System.out.println("Lista actualizada");
//		imp.read();
//		
//		//contar
//		System.out.println("----CONTAR----");
//		imp.contar();
		
		Scanner scan = new Scanner(System.in);
		int menuP = 0, menuS= 0 , indice = 0;
		String marca, modelo, procesador;
		int ram;
		double precio;
		
		do {
			System.out.println("*****M E N U*****");
			System.out.println("1.- CREATE"); //Agregar
			System.out.println("2.- READ"); //Mostrar
			System.out.println("3.- UPDATE"); //Editar
			System.out.println("4.- DELETE"); //Eliminar
			System.out.println("5.- FIND"); //Limpiar
			System.out.println("6.- COUNT"); //Contar
			System.out.println("7.- EXIT");
			System.out.println("ELIGE UNA OPCION DENTRO DEL MENU");
			//Declaracion del bloque TryCatch para evitar que el programa se detenga si el usuario
			//introduce valores no numericos
			try{
				menuP = scan.nextInt(); //espera que la proxima accion o entrada de usuario sea entero
				scan.nextLine(); //especificando que una vez que reciba salte a la sig linea
				
				switch(menuP) {
				case 1:
					System.out.println("<<<<<<<<<C R E A T E>>>>>>>>>");
					System.out.println("Ingresa los siguientes datos para registrar la computadora");
					
					System.out.println("Marca:");
					marca = scan.nextLine();
					
					System.out.println("Modelo");
					modelo = scan.nextLine();
					
					System.out.println("Ram");
					ram = scan.nextInt();
					scan.nextLine(); //Se puede inicializar siempre con scan.nextLine, en este caso es mas directo
					
					System.out.println("Procesador");
					procesador = scan.nextLine();
					
					System.out.println("Precio:");
					precio = scan.nextDouble();
					scan.nextLine();
					
					//Instancias con los valores recibidos del objeto
					auxC = new Computadora(marca, modelo, ram, procesador, precio);
					
					//guardar
					imp.create(auxC);
					break;
				case 2:
					System.out.println("<<<<<<<<<R E A D>>>>>>>>>");
					imp.read();
					break;
				case 3:
					System.out.println("<<<<<<<<<U P D A T E>>>>>>>>>");
					//declaracion de metodo estatico, creamos el metodo
					imprimirDatos(imp); 
					if(imp.lista.size()>0) {
						System.out.println("Elige el indice que desee editar");
						indice = scan.nextInt();
						scan.nextLine();
						auxC = imp.find(indice);
						
						System.out.println("Informacion completa del indice a editar\n" + auxC);
						
						if(indice >= 0 && indice < imp.lista.size()) {
							do {
								System.out.println("****M E N U - E D I T A R****");
								System.out.println("1.- MARCA");
								System.out.println("2.- MODELO");
								System.out.println("3.- RAM");
								System.out.println("4.- PROCESADOR");
								System.out.println("5.- PRECIO");
								System.out.println("6.- SALIR");
								menuS = scan.nextInt();
								scan.nextLine();
								
								switch(menuS) {
								case 1:
									System.out.println("INGRESA LA NUEVA MARCA");
									marca = scan.nextLine();
									auxC.setMarca(marca);
									break;
								case 2:
									System.out.println("INGRESA EL NUEVO MODELO");
									modelo = scan.nextLine();
									auxC.setModelo(modelo);
									break;
								case 3:
									System.out.println("INGRESA LA NUEVA RAM");
									ram = scan.nextInt();
									auxC.setRam(ram);
									break;
								case 4:
									System.out.println("INGRESA EL NUEVO PROCESADOR");
									procesador = scan.nextLine();
									auxC.setProcesador(procesador);
									break;
								case 5:
									System.out.println("INGRESA EL NUEVO PRECIO");
									precio = scan.nextDouble();
									auxC.setPrecio(precio);
									break;
								case 6:
									System.out.println("Regresando al menu principal");
									break;
								default:
									System.out.println("Valor fuera de rango, intenta con un numero del 1 al 6");
									break;
								}
							}while(menuS !=6);
						}else {
							System.out.println("El indice que indico no existe dentro de la lista");
						}
					}
					break;
				case 4:
					System.out.println("<<<<<<<D E L E T E>>>>>>>");
					imprimirDatos(imp);
					if(imp.lista.size() >0) {
						System.out.println("Indique el indice que desee elimminar");
						indice = scan.nextInt();
						scan.nextLine();
						if(indice >=0 && indice < imp.lista.size()) {
							imp.delete(indice);
							System.out.println("Eliminacion exitosa");
						}else {
							System.out.println("El indice que intenta eliminar no existe");
						}
					}
					break;
				case 5:
					System.out.println("<<<<<<<FIND>>>>>>>");
					imprimirDatos(imp);
					if(imp.lista.size()>0) {
						System.out.println("Indique el indice que desee buscar");
						indice = scan.nextInt();
						scan.nextLine();
						if(indice >=0 && indice < imp.lista.size()) {
							auxC = imp.find(indice);
							System.out.println("Informacion completa del objeto encontrado\n" + auxC);
						}else {
							System.out.println("El indice que indico no existe en la lista");
						}
					}
					break;
				case 6:
					System.out.println("<<<<<<<<C O U N T>>>>>>>>");
					imp.contar();
					break;
				case 7:
					System.out.println("Saliendo del menu, vuelve pronto!");
					break;
				default:
					System.out.println("Valor fuera de rango, intenta con un numero del 1 al 7");
					break;
				}
			}catch(InputMismatchException e) {
				System.out.println("Entrada invalida, por favor ingresa un numero");
				scan.nextLine();
			}
		}while(menuP !=7);
	}
	//metodo estatico asociado a la clase, que es un metodo que puedo utilizar en cualquier parte de mi clase
	//sin la necesidad de una instancia, asi se ahorra codigo en vez de for each
	private static void imprimirDatos(Implementacion imp) {
		System.out.println("-----Computadoras Registradas-----");
		if(imp.lista.size() > 0) { //esta esperando que la lista sea mayor a 0
			for(int i = 0; i <imp.lista.size(); i++) {
				System.out.println("La computadora [" + i + "] de marca: " + imp.lista.get(i).getMarca());
			}
		}else {
			System.out.println("No existen computadoras registradas");
		}
		
	}

}
