package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.List;
import java.util.Optional;

public class DataService {

    private static SessionFactory sessionFactory = null;

    private DataService() {}

    public static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            var configuration = new Configuration().configure();
            configuration.setProperty("hibernate.connection.username", System.getenv("DB_USER"));
            configuration.setProperty("hibernate.connection.password", System.getenv("DB_PASSWORD"));
            sessionFactory = configuration.buildSessionFactory();
        }
        return sessionFactory;
    }

    //Registrar nuevas peliculas
    public static Pelicula registrarPelicula(Pelicula pelicula) {
        try (Session session = getSessionFactory().openSession()) {
            session.beginTransaction();
            Pelicula managed = session.merge(pelicula);
            session.getTransaction().commit();
            return managed;
        }
    }

    //Obtener opiniones por usuario
    public static List<Opinion> findOpinionesByUsuario(String email) {
        try (Session session = getSessionFactory().openSession()) {
            return session.createQuery("FROM Opinion o JOIN FETCH o.pelicula WHERE o.usuario = :email", Opinion.class)
                    .setParameter("email", email)
                    .list();
        }
    }

    // Registrar opinion para una pelicula
    public static Opinion registrarOpinionParaPelicula(Opinion opinion, Integer peliculaId) {
        try (Session session = getSessionFactory().openSession()) {
            session.beginTransaction();
            Pelicula pelicula = session.find(Pelicula.class, peliculaId);
            if (pelicula != null) {
                pelicula.getOpiniones().add(opinion);
                opinion.setPelicula(pelicula);
                session.merge(pelicula);
                session.getTransaction().commit();
                return opinion;
            }
            session.getTransaction().rollback();
            return null;
        }
    }

    // Listar peliculas con puntuacion media baja
    public static List<String> findPeliculasConPuntuacionIgualOMenorA(int puntuacion) {
        try (Session session = getSessionFactory().openSession()) {
            return session.createQuery(
                    "SELECT p.titulo FROM Pelicula p JOIN p.opiniones o GROUP BY p.id, p.titulo HAVING AVG(o.puntuacion) <= :puntuacion", String.class)
                    .setParameter("puntuacion", (double) puntuacion)
                    .list();
        }
    }

}
