package com.mx.Serie;

public class Principal {

	public static void main(String[] args) {
		//Crear arrays con 5 espacios en memoria
        Serie[] series = new Serie[5];
        Videojuego[] videojuegos = new Videojuego[5];

        //Crear objetos de distintos constructores
        series[0] = new Serie("Breaking Bad", 5, "Drama", "Vince Gilligan");
        series[1] = new Serie("Stranger Things","Hermanos Duffer");
        series[2] = new Serie("You", 3, "Suspenso", "Greg Berlanti");
        series[3] = new Serie();
        series[4] = new Serie("Elite", 8, "Drama", " Darío Madrona");

        videojuegos[0] = new Videojuego("Zelda", 50, "Aventura", "Nintendo");
        videojuegos[1] = new Videojuego("FIFA 24", 30);
        videojuegos[2] = new Videojuego("Minecraft", 80, "Sandbox", "Mojang");
        videojuegos[3] = new Videojuego();
        videojuegos[4] = new Videojuego("Mario Kart", 20, "Carreras", "Nintendo");

        //Entregar algunos objetos, llama a los metodos de la interfaz
        series[0].entregar();
        series[2].entregar();

        videojuegos[2].entregar();
        videojuegos[4].entregar();

        //Contar entregados y devolverlos

        int seriesEntregadas = 0;
        int videojuegosEntregados = 0;

        for (int i = 0; i < series.length; i++) {
            if (series[i].isEntregado()) { //si esta en true 
                seriesEntregadas++; //aumentamos el contador
                series[i].devolver(); //devuelve entregado=false
            }
        }

        for (int i = 0; i < videojuegos.length; i++) {
            if (videojuegos[i].isEntregado()) {
                videojuegosEntregados++;
                videojuegos[i].devolver();
            }
        }

        System.out.println("Series entregadas: " + seriesEntregadas);
        System.out.println("Videojuegos entregados: " + videojuegosEntregados);

        //Buscar la serie con más temporadas
        Serie serieMayor = series[0];

        for (int i = 1; i < series.length; i++) {
            if (series[i].compareTo(serieMayor) == 1) { //compareTo en la clase serie compara el numero de temporadas, si tiene mas temporadas la guardamos como nueva mayor
                serieMayor = series[i];
            }
        }

        //Buscar el videojuego con más horas estimadas
        Videojuego videojuegoMayor = videojuegos[0];

        for (int i = 1; i < videojuegos.length; i++) {
            if (videojuegos[i].compareTo(videojuegoMayor) == 1) { 
                videojuegoMayor = videojuegos[i];
            }
        }

        //Mostrar resultados
        System.out.println("\nSerie con más temporadas:");
        System.out.println(serieMayor);

        System.out.println("\nVideojuego con más horas estimadas:");
        System.out.println(videojuegoMayor);
    }

}
