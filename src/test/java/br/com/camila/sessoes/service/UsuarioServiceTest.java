package br.com.camila.sessoes.service;

import br.com.camila.sessoes.model.Usuario;
import br.com.camila.sessoes.repository.UsuarioRepositoryEmMemoria;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class UsuarioServiceTest {

    @Test
    void cadastraUsuarioComNomeNovo() {
        UsuarioService service = new UsuarioService(new UsuarioRepositoryEmMemoria());
//
//        Isso a cima se chama de injeção de dependência. Estamos criando um objeto da classe UsuarioService e ele recebe já no construtor, como parametro um outro objeto da classe UsuarioRepositorioEmMemoria. Uma classe tem os servicos, outra apenas guarda. Fazemos isso para depois poder colocar uma base de dados no lugar do repositorio.
//        UsuarioRepositoryEmMemoria repositorio = new UsuarioRepositoryEmMemoria();
//        UsuarioService service = new UsuarioService(repositorio);

        service.cadastrar("Camila");

        List<Usuario> usuarios = service.listar();
        assertEquals(1, usuarios.size());
        assertEquals("Camila", usuarios.get(0).getNome());
    }

    @Test
    void naoCadastraNomeRepetido() {
        UsuarioService service = new UsuarioService(new UsuarioRepositoryEmMemoria());
        service.cadastrar("Camila");

        assertThrows(IllegalArgumentException.class, () -> service.cadastrar("Camila"));

        assertEquals(1, service.listar().size());


    }

    @Test
    void naoCadastrarNomeVazio() {
        UsuarioService service = new UsuarioService(new UsuarioRepositoryEmMemoria());


        assertThrows(IllegalArgumentException.class, () -> service.cadastrar(""));
        assertEquals(0, service.listar().size());

    }

    @Test
    void naoCadastraNomeRepetidoComMaiusculasDiferentes() {
        UsuarioService service = new UsuarioService(new UsuarioRepositoryEmMemoria());
        service.cadastrar("Camila");

        assertThrows(IllegalArgumentException.class, () -> service.cadastrar("camila"));
        assertEquals(1, service.listar().size());

    }


}