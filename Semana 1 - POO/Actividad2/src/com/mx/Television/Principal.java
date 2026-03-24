package com.mx.Television;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		//instancias
		Television tele1 = new Television("Samsung", "neo", 54,4,6756);
		Television tele2 = new Television("LG", "QNED", 59,7,4342);
		Television tele3 = new Television("Sony", "neo", 75,3,7667);
		Television tele4 = new Television("TCL", "neo", 43,2,3235);
		Television tele5 = new Television("Hisense", "oled", 76,1,4242);

		//instancia implementacion
		Implementacion imp = new Implementacion();
		
		//objeto auxiliar
		Television auxT = null;
		
		//crear
		imp.create(tele1);
		imp.create(tele2);
		imp.create(tele3);
		imp.create(tele4);
		imp.create(tele5);
		
//		//leer
//		imp.read();
//		
//		//buscar
//		System.out.println("----BUSCAR----");
//		auxT=imp.find(1);
//		System.out.println("Objeto encontrado\n " + auxT);
//		
//		//editar
//		System.out.println("----EDITAR----");
//		auxT=imp.find(1);
//		auxT.setMarca("Xiaomi");
//		imp.update(1, tele3);
//		System.out.println("Objeto editado\n" + auxT);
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
		int menuP = 0, menuS = 0, indice = 0;
		String marca,modelo;
		int pulgadas,resolucion;
		double precio;
		
		do {
			System.out.println("*****M E N U*****");
			System.out.println("1.- CREATE");
			System.out.println("2.- READ");
			System.out.println("3.- UPDATE");
			System.out.println("4.- DELETE");
			System.out.println("5.- FIND");
			System.out.println("6.- COUNT");
			System.out.println("7.- EXIT");
			System.out.println("ELIGE UNA OPCION DENTRO DEL MENU");
			
			//Declaracion del bloque TryCatch
			try {
				menuP = scan.nextInt();
				scan.nextLine();
				
				switch(menuP) {
				case 1:
					System.out.println("<<<<<<<<<C R E A T E>>>>>>>>>");
					System.out.println("Ingresa los siguientes datos para registrar la television");
					
					System.out.println("Marca:");
					marca = scan.nextLine();
					
					System.out.println("Modelo:");
					modelo = scan.nextLine();
					
					System.out.println("Pulgadas:");
					pulgadas = scan.nextInt();
					
					System.out.println("Resolucion");
					resolucion = scan.nextInt();
					
					System.out.println("Precio");
					precio = scan.nextDouble();
					
					//Instancias con los valores
					auxT = new Television(marca, modelo, pulgadas, resolucion, precio);
					
					//Validación de duplicados
					boolean existe = false;

					for (Television t : imp.lista) {
					    if (t.getMarca().equalsIgnoreCase(marca) &&
					        t.getModelo().equalsIgnoreCase(modelo)) {
					        existe = true;
					        break;
					    }
					}

					if (existe) {
					    System.out.println("Error: Ya existe una televisión con esa marca y modelo.");
					} else {
						//guardar
					    imp.create(auxT);
					}
					break;
				case 2:
					System.out.println("<<<<<<<<<R E A D>>>>>>>>>");
					imp.read();
					break;
				case 3:
					System.out.println("<<<<<<<<<U P D A T E>>>>>>>>>");
					imprimirDatos(imp);
					if(imp.lista.size()>0) {
						System.out.println("Elige el indice que desee editar");
						indice=scan.nextInt();
						scan.nextLine();
						auxT=imp.find(indice);
						
						System.out.println("Informacion completa del indice a editar\n" + auxT);
						
						if(indice >=0 && indice < imp.lista.size()) {
							do {
								System.out.println("****M E N U - E D I T A R****");
								System.out.println("1.- MARCA");
								System.out.println("2.- MODELO");
								System.out.println("3.- PULGADAS");
								System.out.println("4.- RESOLUCION");
								System.out.println("5.- PRECIO");
								System.out.println("6.- SALIR");
								menuS = scan.nextInt();
								scan.nextLine();
								
								switch(menuS) {
								case 1:
									System.out.println("INGRESA LA NUEVA MARCA:");
									marca = scan.nextLine();
									auxT.setMarca(marca);
									break;
								case 2:
									System.out.println("INGRESA EL NUEVO MODELO:");
									modelo = scan.nextLine();
									auxT.setModelo(modelo);
									break;
								case 3:
									System.out.println("INGRESA LAS NUEVAS PULGADAS:");
									pulgadas = scan.nextInt();
									auxT.setPulgadas(pulgadas);
									break;
								case 4:
									System.out.println("INGRESA LA NUEVA RESOLUCION");
									resolucion = scan.nextInt();
									auxT.setResolucion(resolucion);
									break;
								case 5:
									System.out.println("INGRESA EL NUEVO PRECIO");
									precio = scan.nextDouble();
									auxT.setPrecio(precio);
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
					System.out.println("<<<<<<<<<D E L E T E>>>>>>>>>");
					imprimirDatos(imp);
				    if (imp.lista.size() > 0) {

				        System.out.println("Ingresa la marca de la televisión a eliminar:");
				        String marcaEliminar = scan.nextLine();

				        System.out.println("Ingresa el modelo de la televisión a eliminar:");
				        String modeloEliminar = scan.nextLine();

				        boolean eliminado = false;

				        for (int i = 0; i < imp.lista.size(); i++) {

				            Television t = imp.lista.get(i);

				            if (t.getMarca().equalsIgnoreCase(marcaEliminar) &&
				                t.getModelo().equalsIgnoreCase(modeloEliminar)) {

				                imp.lista.remove(i);
				                eliminado = true;
				                System.out.println("Eliminación exitosa");
				                break;
				            }
				        }

				        if (!eliminado) {
				            System.out.println("No se encontró una televisión con esos datos.");
				        }

				    } else {
				        System.out.println("La lista está vacía.");
				    }

				    break;
				case 5:
					System.out.println("<<<<<<<FIND>>>>>>>");
					imprimirDatos(imp);
					if(imp.lista.size()>0) {
						System.out.println("Ingresa la marca a buscar:");
				        String marcaBuscar = scan.nextLine();

				        boolean encontrado = false;

				        for (int i = 0; i < imp.lista.size(); i++) {

				            Television t = imp.lista.get(i);

				            if (t.getMarca().equalsIgnoreCase(marcaBuscar)) {
				                System.out.println("[" + i + "] " + t);
				                encontrado = true;
				            }
				        }

				        if (!encontrado) {
				            System.out.println("No se encontró ninguna televisión con esa marca.");
				        }

				    } else {
				        System.out.println("La lista está vacía.");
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
	//metodo estatico asociado a la clase
	private static void imprimirDatos(Implementacion imp) {
		System.out.println("-----Televisores Registradas-----");
		if(imp.lista.size()>0) {
			for(int i=0; i<imp.lista.size(); i++) {
				System.out.println("La television [" + i + "] de marca: " + imp.lista.get(i).getMarca());
				System.out.println("Modelo: " + imp.lista.get(i).getModelo());
			}
		}else {
			System.out.println("No existen televisores registrados");
		}
			
	}
	
}
