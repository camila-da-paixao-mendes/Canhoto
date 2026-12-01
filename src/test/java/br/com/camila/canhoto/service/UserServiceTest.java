package br.com.camila.canhoto.service;

import br.com.camila.canhoto.model.User;
import br.com.camila.canhoto.repository.InMemoryUserRepository;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class UserServiceTest {

    @Test
    void registersUserWithNewName() {
        UserService service = new UserService(new InMemoryUserRepository());
//
//        Isso a cima se chama de injeção de dependência. Estamos criando um objeto da classe UserService e ele recebe já no construtor, como parametro um outro objeto da classe InMemoryUserRepository. Uma classe tem os servicos, outra apenas guarda. Fazemos isso para depois poder colocar uma base de dados no lugar do repositorio.
//        InMemoryUserRepository repository = new InMemoryUserRepository();
//        UserService service = new UserService(repository);

        service.register("Camila");

        List<User> users = service.listAll();
        assertEquals(1, users.size());
        assertEquals("Camila", users.get(0).getName());
    }

    @Test
    void rejectsDuplicateName() {
        UserService service = new UserService(new InMemoryUserRepository());
        service.register("Camila");

        assertThrows(IllegalArgumentException.class, () -> service.register("Camila"));

        assertEquals(1, service.listAll().size());
    }

    @Test
    void rejectsBlankName() {
        UserService service = new UserService(new InMemoryUserRepository());

        assertThrows(IllegalArgumentException.class, () -> service.register(""));

        assertEquals(0, service.listAll().size());
    }

    @Test
    void rejectsDuplicateNameIgnoringCase() {
        UserService service = new UserService(new InMemoryUserRepository());
        service.register("Camila");

        assertThrows(IllegalArgumentException.class, () -> service.register("camila"));

        assertEquals(1, service.listAll().size());
    }
}
