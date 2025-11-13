package org.example.dao;


import jakarta.transaction.Transactional;
import org.example.models.Persona;

import java.util.List;

@Transactional
public interface PersonaDao {

    List<Persona> obtenerPersona();

}
