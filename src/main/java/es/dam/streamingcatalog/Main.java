package es.dam.streamingcatalog;

import es.dam.streamingcatalog.model.*;
import es.dam.streamingcatalog.repository.*;
import jakarta.persistence.*;

/*
 Crear un Estudio 
Crear dos Peliculas asociadas
Actualizar el año de una Pelicula
Buscar películas posteriores a un año
Eliminar el Estudio y observar qué ocurre con Peliculas y Criticas
*/
public class Main {
    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("streamingPU");
        EntityManager em = emf.createEntityManager();

        EstudioRepository er = new EstudioRepository(em);
        PeliculaRepository pr = new PeliculaRepository(em);

        Estudio es = new Estudio("estudio1", 2000);
        Pelicula p1 = new Pelicula("pelicula1", 2001, "fantasia");
        Pelicula p2 = new Pelicula("pelicula2", 2006, "accion");

        es.addPelicula(p1);
        es.addPelicula(p2);

        er.create(es);

        p1.setAnio_lazamiento(2002);
        pr.update(p1);

        pr.findByAnioMayorQue(2001).forEach(p -> System.out.println(p.getTitulo()));

        er.delete(es);

        em.close();
        emf.close();

    }
}
