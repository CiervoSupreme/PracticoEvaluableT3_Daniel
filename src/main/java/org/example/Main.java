package org.example;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        // Registrar pelicula
        System.out.println("\n---Registrando nueva película ---");
        Pelicula nuevaPelicula = new Pelicula();
        nuevaPelicula.setTitulo("Pulp Fiction");
        Pelicula peliculaRegistrada = DataService.registrarPelicula(nuevaPelicula);
        System.out.println("Película registrada: " + peliculaRegistrada.getTitulo() + " con ID: " + peliculaRegistrada.getId());

        Pelicula otraPelicula = new Pelicula();
        otraPelicula.setTitulo("Matrix");
        Pelicula otraPeliculaRegistrada = DataService.registrarPelicula(otraPelicula);
        System.out.println("Película registrada: " + otraPeliculaRegistrada.getTitulo() + " con ID: " + otraPeliculaRegistrada.getId());



        // Registrar opiniones para una película concreta
        System.out.println("\n---Registrando opiniones para una película ---");
        Pelicula peliculaParaOpinar = new Pelicula();
        peliculaParaOpinar.setTitulo("Underated");
        peliculaParaOpinar = DataService.registrarPelicula(peliculaParaOpinar);
        System.out.println("Película creada para opinar: " + peliculaParaOpinar.getTitulo());

        Opinion opinion1 = new Opinion();
        opinion1.setDescripcion("No esta mal.");
        opinion1.setUsuario("tarantinofan@mail.com");
        opinion1.setPuntuacion(7);
        DataService.registrarOpinionParaPelicula(opinion1, peliculaRegistrada.getId());
        System.out.println("Opinión registrada para " + peliculaRegistrada.getTitulo());

        Opinion opinion2 = new Opinion();
        opinion2.setDescripcion("Podría ser mejor.");
        opinion2.setUsuario("filmcritic@mail.com");
        opinion2.setPuntuacion(4);
        DataService.registrarOpinionParaPelicula(opinion2, otraPeliculaRegistrada.getId());
        System.out.println("Opinión registrada para " + otraPeliculaRegistrada.getTitulo());

        Opinion opinion3 = new Opinion();
        opinion3.setDescripcion("Basura");
        opinion3.setUsuario("filmcritic@mail.com");
        opinion3.setPuntuacion(2);
        DataService.registrarOpinionParaPelicula(opinion3, peliculaParaOpinar.getId());
        System.out.println("Opinión registrada para " + peliculaParaOpinar.getTitulo());



        // ---Obtener todas las opiniones de un usuario específico ---
        System.out.println("\n---Obteniendo opiniones del usuario 'tarantinofan@mail.com' ---");
        List<Opinion> opinionesUsuario = DataService.findOpinionesByUsuario("tarantinofan@mail.com");
        if (opinionesUsuario.isEmpty()) {
            System.out.println("Este usuario no tiene opiniones.");
        } else {
            opinionesUsuario.forEach(o -> System.out.println(
                    " - Película: " + (o.getPelicula() != null ? o.getPelicula().getTitulo() : "N/A") +
                            ", Puntuación: " + o.getPuntuacion() + ", Desc: " + o.getDescripcion()));
        }




        // ---Obtener listado de películas con puntuación igual o menor a 3 ---
        System.out.println("\n---Obteniendo películas con puntuación <= 3 ---");
        List<String> peliculasConBajaPuntuacion = DataService.findPeliculasConPuntuacionIgualOMenorA(3);
        if (peliculasConBajaPuntuacion.isEmpty()) {
            System.out.println("No hay películas con puntuación igual o menor a 3.");
        } else {
            System.out.println("Películas encontradas:");
            peliculasConBajaPuntuacion.forEach(titulo -> System.out.println(" - " + titulo));
        }
    }
}
