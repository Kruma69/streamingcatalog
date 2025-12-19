package es.dam.streamingcatalog.repository;

import es.dam.streamingcatalog.model.Estudio;
import jakarta.persistence.EntityManager;

public class EstudioRepository {

    private EntityManager em;

    public EstudioRepository(EntityManager em) {
        this.em = em;
    }

    public void create(Estudio e) {
        em.getTransaction().begin();
        em.persist(e);
        em.getTransaction().commit();
    }

    public Estudio find(long id) {
        return em.find(Estudio.class, id);
    }

    public void delete(Estudio e) {
        em.getTransaction().begin();
        em.remove(e);
        em.getTransaction().commit();
    }
}
