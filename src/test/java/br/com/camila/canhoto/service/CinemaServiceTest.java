package br.com.camila.canhoto.service;

import br.com.camila.canhoto.model.Cinema;
import br.com.camila.canhoto.repository.InMemoryCinemaRepository;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CinemaServiceTest {

    @Test
    void registersCinema() {
        CinemaService service = new CinemaService(new InMemoryCinemaRepository());

        service.register("Cinemateca do MAM", "Aterro do Flamengo", "Rio de Janeiro", -22.913, -43.171);

        List<Cinema> cinemas = service.listAll();
        assertEquals(1, cinemas.size());
        assertEquals("Cinemateca do MAM", cinemas.get(0).getName());
    }

    @Test
    void rejectsDuplicateCinemaName() {
        CinemaService service = new CinemaService(new InMemoryCinemaRepository());

        service.register("Cinemateca do MAM", "Aterro do Flamengo", "Rio de Janeiro", -22.913, -43.171);

        assertThrows(IllegalArgumentException.class, () -> service.register("cinemateca do mam", "Aterro do Flamengo", "Rio de Janeiro", -22.913, -43.171));
        assertEquals(1, service.listAll().size());
    }

    @Test
    void rejectsDuplicateCinemaNameIgnoringSpaces() {
        CinemaService service = new CinemaService(new InMemoryCinemaRepository());

        service.register("Cinemateca do MAM", "Aterro do Flamengo", "Rio de Janeiro", -22.913, -43.171);

        assertThrows(IllegalArgumentException.class, () -> service.register("cinemateca do mam  ", "Aterro do Flamengo", "Rio de Janeiro", -22.913, -43.171));
        assertEquals(1, service.listAll().size());
    }

    @Test
    void rejectsBlankCinemaName() {
        CinemaService service = new CinemaService(new InMemoryCinemaRepository());

        assertThrows(IllegalArgumentException.class, () -> service.register("", "Rua do Catete, 307", "Rio de Janeiro", -22.9265, -43.1765));

        assertEquals(0, service.listAll().size());
    }
}
