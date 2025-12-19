package es.dam.streamingcatalog.repository;

import java.util.List;

import es.dam.streamingcatalog.model.Pelicula;
import jakarta.persistence.EntityManager;

public class PeliculaRepository {

    private EntityManager em;

    public PeliculaRepository(EntityManager em) {
        this.em = em;
    }

    public void update(Pelicula p) {
        em.getTransaction().begin();
        em.merge(p);
        em.getTransaction().commit();
    }

    public List<Pelicula> findByAnioMayorQue(int anio) {
        String jpql = "SELECT p FROM Pelicula p WHERE p.anioLanzamiento > :anio";
        return em.createQuery(jpql, Pelicula.class)
                .setParameter("anio", anio)
                .getResultList();
    }
}