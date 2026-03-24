package Polimorfismo;

import Entidades.Deportivo;
import Entidades.PickUp;
import Entidades.Turismo;
import Entidades.Vehiculo;

public class Principal {

	public static void main(String[] args) {
		//generar un array(arreglo): es una estructura de dato
		Vehiculo[]veh = new Vehiculo[4];
		
		veh[0] = new Vehiculo("Honda", "civic","2002");
		veh[1] = new Deportivo("Ford","GT","2003","8");
		veh[2] = new PickUp("Toyota","Tahoma", "2010", "30");
		veh[3] = new Turismo("Mercedes-Benz","Spinter", "2020","20");
		
		for(Vehiculo auto : veh) {
			System.out.println(auto.mostrarDatos());
			System.out.println(auto);
		}
		

	}

}
