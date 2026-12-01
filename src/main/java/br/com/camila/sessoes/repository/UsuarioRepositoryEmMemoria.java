package br.com.camila.sessoes.repository;

import br.com.camila.sessoes.model.Usuario;

import java.util.ArrayList;
import java.util.List;

public class UsuarioRepositoryEmMemoria implements UsuarioRepository{

    private final List<Usuario> usuarios = new ArrayList<>();

    @Override
    public void salvar(Usuario usuario) {
        usuarios.add(usuario);
    }

    @Override
    public List<Usuario> listarTodos() {
        return List.copyOf(usuarios);
    }
}
