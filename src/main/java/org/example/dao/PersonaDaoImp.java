package org.example.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.example.models.Persona;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Repository
@Transactional
public class PersonaDaoImp implements PersonaDao {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Persona> obtenerPersona() {

        String query = "from Persona";


        return entityManager.createQuery(query).getResultList();

    }
}
