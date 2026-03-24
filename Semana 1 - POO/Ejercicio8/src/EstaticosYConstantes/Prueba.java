package EstaticosYConstantes;

public class Prueba {

	public static void main(String[] args) {
		
		//Instanciar Principal
		Principal obj = new Principal();
		
		//acceder a los miembros
		System.out.println("Valor de una variable mediante instancia " + obj.frase2);
		//nombre de la variable y . para acceder a la instancia o para acceder a un metodo seria:
		System.out.println("Valor de una variable a traves de una clase " + Principal.frase1);
		 

	}

}
