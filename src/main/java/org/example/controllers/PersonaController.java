package org.example.controllers;

import org.example.dao.PersonaDao;
import org.example.models.Persona;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class PersonaController {

    @Autowired
    private PersonaDao personaDao;

    @RequestMapping(value="api/personas")
    public List<Persona> getPersona(){

        List<Persona> per= personaDao.obtenerPersona();

        return per;

    }
}
