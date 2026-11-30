package br.com.camila.sessoes.repository;

import br.com.camila.sessoes.model.Usuario;

import java.util.List;

public interface UsuarioRepository {

    void salvar(Usuario usuario);

    List<Usuario> listarTodos();
}