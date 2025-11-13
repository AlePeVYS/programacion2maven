package org.example.dao;

import org.example.models.Usuario;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface UsuarioDao {

    List<Usuario> getUsuarios();

    void eliminar(Long id);

    void registrar(Usuario usuario);

    boolean verificarCredenciales(Usuario usuario);
}
