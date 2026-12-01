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
        List<Usuario> lista = listar();
        nome = nome.trim();
        if (nome.isBlank()) {
            throw new IllegalArgumentException("O nome não pode ficar vazio");
        }

        for (Usuario item: lista) {
            if (item.getNome().equalsIgnoreCase(nome)) {
                throw new IllegalArgumentException("Já existe um usuário com esse nome.");
            }
        }


        Usuario usuario = new Usuario(nome);
        repositorio.salvar(usuario);

    }

    public List<Usuario> listar() {
        return repositorio.listarTodos();
    }

}
