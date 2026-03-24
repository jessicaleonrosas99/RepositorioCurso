package com.mx.Diccionario;

import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        Implementacion dic = new Implementacion(); // instanciamos la implementación
        int opcion; // variable para guardar la opción que el usuario elige del menú

        do {
            System.out.println("\n--- MENÚ DEL DICCIONARIO ---");
            System.out.println("1. Agregar palabra");
            System.out.println("2. Buscar palabra");
            System.out.println("3. Actualizar palabra");
            System.out.println("4. Eliminar palabra");
            System.out.println("5. Mostrar todas las palabras");
            System.out.println("6. Salir");
            System.out.print("Elige una opción: ");

            opcion = sc.nextInt();// leemos la opción
            sc.nextLine(); // limpiar buffer de teclado

            switch (opcion) {

                case 1:
                    System.out.print("Palabra en inglés: ");
                    String inglesCreate = sc.nextLine();

                    System.out.print("Traducción al español: ");
                    String espanolCreate = sc.nextLine();

                 // Llamamos al método create del objeto diccionario
                    dic.create(inglesCreate, espanolCreate);
                    System.out.println("Palabra agregada.");
                    break;

                case 2:
                    System.out.print("Palabra a buscar: ");
                    String inglesFind = sc.nextLine();

                    String traduccion = dic.find(inglesFind);
                    
                 // Validamos si la palabra existe
                    if (traduccion != null) {
                        System.out.println("Traducción: " + traduccion);
                    } else {
                        System.out.println("La palabra no existe.");
                    }
                    break;

                case 3:
                    System.out.print("Palabra a actualizar: ");
                    String inglesUpdate = sc.nextLine();

                    System.out.print("Nueva traducción: ");
                    String espanolUpdate = sc.nextLine();

                 // Llamamos al método update para reemplazar la traducción
                    dic.update(inglesUpdate, espanolUpdate);
                    System.out.println("Palabra actualizada.");
                    break;

                case 4:
                    System.out.print("Palabra a eliminar: ");
                    String inglesDelete = sc.nextLine();

                 // Llamamos al método delete para eliminar la entrada del HashMap
                    dic.delete(inglesDelete);
                    System.out.println("Palabra eliminada (si existía).");
                    break;

                case 5:
                // Llamamos al método read para mostrar todo el diccionario
                    System.out.println("\n--- LISTA DE PALABRAS ---");
                    dic.read(); // imprime todo el HashMap
                    break;

                case 6:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción inválida, intenta de nuevo.");
            }

        } while (opcion != 6);

        sc.close();

	}

}
