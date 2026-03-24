package com.mx.ClaseAbstracta;

public class Principal {
	public static void main(String[] args) {

	//instancia de medico
	Medico medico = new Medico("Jose", "Huerta", 29, 423242, "UNAM", 5, "Medico Familiar", "colita de rana", 700);
	System.out.println(medico);
	medico.trabajar();
	medico.cobrar(medico.getEspecialidad(), medico.getCostoConsulta());
	
	//instanciar abogado
	Abogado abogado = new Abogado("Juan", "Morales", 26, 54423212, "Buap", 6, "Abogado litigante", "Bufete hermanos morales", 500);
	System.out.println(abogado);
	abogado.trabajar();
	abogado.cobrar(abogado.getTipo(), abogado.getHonorarios());
	}
}
