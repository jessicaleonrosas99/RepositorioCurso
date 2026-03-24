package Principal;
@FunctionalInterface //este es un marador especial que esta es una interface funcional
//Interface funcional:Es una interface con un solo metodo, y se usan para las expresiones lambda
public interface ISaludo {
//al utilizar el marcador, la interface esta obligada 
	public String saludar(String saludo, String despedida);
	
}
