package Principal;

import Entidades.Fruta;
import Entidades.Juguete;
import Implementacion.ImplementacionFruta;

public class Principal {

	public static void main(String[] args) {
		//instanciar Fruta
		Fruta f1 = new Fruta("Mango", "Amarillo", 1, 20, "verano");
		Fruta f2 = new Fruta("Sandia", "verde", 1, 15, "Todo el anio");
		Fruta f3 = new Fruta("Mandarina", "naranja", 1,25,"Otoño");
		
		//Implementacion
		ImplementacionFruta impF = new ImplementacionFruta();
		
		Fruta auxF = null;
		
		//guardar
		impF.create(f1.getNombre(), f1);
		impF.create(f2.getNombre(), f2);
		impF.create(f3.getNombre(), f3);
		
		//leer
		impF.read();
		
		//buscar
		//casteo:cambio de datos, aplica cuando tenemos diferentes objetos
		auxF = (Fruta) impF.find(f1.getNombre());
		
		System.out.println("Encontrado " + auxF);
		
		//eliminar
		auxF = (Fruta) impF.find(f1.getNombre());
		impF.delete(auxF.getNombre());
		impF.read();
		
		//contar
		impF.count();
		
		//instancia de Juguete
		System.out.println("-------JUGUETE------");
		Juguete toy = new Juguete(65L, null, null, 0, null);
		//instanciar implementacion de juguete
		
		

	}

}
