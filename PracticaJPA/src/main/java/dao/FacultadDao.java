package dao;

import interfaces.IFacultad;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import models.Facultad;

import java.util.List;

public class FacultadDao implements IFacultad {

    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("mpu");

    @Override
    public void guardar(Facultad facultad) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(facultad);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public List<Facultad> listar(){
        EntityManager em = emf.createEntityManager();
        List<Facultad> facultades = em.createNamedQuery("FROM Facultad", Facultad.class).getResultList();
        em.close();
        return facultades;
    }
}
