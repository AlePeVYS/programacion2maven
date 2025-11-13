package org.example.dao;

import de.mkammerer.argon2.Argon2;
import de.mkammerer.argon2.Argon2Factory;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.example.models.Usuario;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import javax.swing.text.html.parser.Entity;
import java.util.List;

@Repository
@Transactional
public class UsuarioDaoImp implements UsuarioDao {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Usuario> getUsuarios() {

        String query = "from Usuario";


        return entityManager.createQuery(query).getResultList();

    }

    @Override
    public void eliminar(Long id) {

        Usuario usuario=entityManager.find(Usuario.class, id);

        entityManager.remove(usuario);

    }

    @Override
    public void registrar(Usuario usuario) {

        entityManager.merge(usuario);

    }

    @Override
    public boolean verificarCredenciales(Usuario usuario) {

        String query = "FROM Usuario WHERE email= :email";

        List<Usuario> lista= entityManager.createQuery(query).setParameter("email", usuario.getEmail()).getResultList();
        if(lista.isEmpty()) {
            return false;
        }

        String passHasheada= lista.get(0).getPassword();

        Argon2 argon2 = Argon2Factory.create(Argon2Factory.Argon2Types.ARGON2id);

                boolean passEsIgual=argon2.verify(passHasheada, usuario.getPassword());


        return passEsIgual;


    }

}
