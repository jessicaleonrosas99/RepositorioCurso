package EstaticosYConstantes;

public class Principal {
	
	//miembro Estatico:Metodos o atributos que se asocian a una clase en lugar de una instancia
	//miembros constantes:son variables que durante la ejecucion no cambian
	
	//miembro estatico:variable asociada a una clase
	public static String frase1 = "Miembro estatico";
	
	//Constante o variable final:No cambia despues de la inicializacion
	public final String frase2 = "Variable final constante";
	
	//Constante estatica: variable final asociada a una clase
	public static final String frase3 = "Variable final estatica";

	//void es una palabra reservada de Java que se usa para indicar que un método no devuelve ningún valor.
	public static void main(String[] args) {
		
		//acceso a miembros estaticos, directamente de mi clase
		System.out.println(frase1);
		System.out.println(frase3);
		
		//ejemplo, calcular el area de un circulo
		float radio = 5;
		double area = calcularAreaCirculo(radio);
		System.out.println("El area del circulo con radio de "+ radio + " es de "+area);
		
	}//fin del metodo main
	
	//metodo estatico asociado a mi clase
	public static double calcularAreaCirculo(float radio) {
		return Math.PI * (radio * radio);
	}

}
