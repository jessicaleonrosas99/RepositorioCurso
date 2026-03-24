package Implementacion;
//crear una implementacion especifica para fruta, sin la necesdida de repetir codigo
//con la palabra reservada extends vamos a heredar todos de la implementacion generica y
//tambien la declaracion del hash
public class ImplementacionFruta extends ImplementacionGenerica{
	
	public void count() {
		System.out.println("Existen " + hash.size() + "frutas en el hash");
	}
	

}
