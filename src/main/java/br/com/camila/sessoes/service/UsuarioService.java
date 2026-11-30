package br.com.camila.sessoes.service;

import br.com.camila.sessoes.repository.UsuarioRepository;

public class UsuarioService {
    private final UsuarioRepository repositorio;

    public UsuarioService(UsuarioRepository repositorio) {
        this.repositorio = repositorio;
    }

    void cadastrar(String nome) {
        usuarios.add(nome);
    }

}
