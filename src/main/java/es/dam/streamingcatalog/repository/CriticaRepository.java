package es.dam.streamingcatalog.repository;

import es.dam.streamingcatalog.model.Critica;
import jakarta.persistence.EntityManager;

public class CriticaRepository {

    EntityManager em;

    public CriticaRepository(EntityManager em) {
        this.em = em;
    }

    public void create(Critica c) {
        em.getTransaction().begin();
        em.persist(c);
        em.getTransaction().commit();
    }
}
