package br.com.camila.sessoes.service;

import br.com.camila.sessoes.model.Usuario;
import br.com.camila.sessoes.repository.UsuarioRepository;

import java.util.List;

public class UsuarioService {
    private final UsuarioRepository repositorio;

    public UsuarioService(UsuarioRepository repositorio) {
        this.repositorio = repositorio;
    }

    public void cadastrar(String nome) {
        Usuario usuario = new Usuario(nome);
        repositorio.salvar(usuario);
    }

    public List<Usuario> listar() {
        return repositorio.listarTodos();
    }

}
