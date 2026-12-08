package br.com.camila.canhoto.service;

import br.com.camila.canhoto.model.Auditorium;
import br.com.camila.canhoto.model.AuditoriumType;
import br.com.camila.canhoto.model.Cinema;
import br.com.camila.canhoto.repository.InMemoryAuditoriumRepository;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AuditoriumServiceTest {

    @Test
    void registersAuditorium() {
        AuditoriumService auditoriumService = new AuditoriumService(new InMemoryAuditoriumRepository());
        Cinema saoLuiz = new Cinema("Kinoplex São Luís", "Rua do Catete, 307", "Rio de Janeiro", -22.9265, -43.1765);

        auditoriumService.register("Sala 1", saoLuiz, Set.of());
        List<Auditorium> auditoriums = auditoriumService.listAll();

        assertEquals(1, auditoriums.size());
        assertEquals(1, auditoriumService.listByCinema(saoLuiz).size());
    }

    @Test
    void listsOnlyAuditoriumsOfTheGivenCinema() {
        AuditoriumService auditoriumService = new AuditoriumService(new InMemoryAuditoriumRepository());
        Cinema saoLuiz = new Cinema("Kinoplex São Luís", "Rua do Catete, 307", "Rio de Janeiro", -22.9265, -43.1765);
        Cinema cinemateca = new Cinema("Cinemateca do MAM", "Aterro do Flamengo", "Rio de Janeiro", -22.913, -43.171);

        auditoriumService.register("Sala 1", saoLuiz, Set.of());
        auditoriumService.register("Sala", cinemateca, Set.of());

        List<Auditorium> auditoriumsSaoLuiz = auditoriumService.listByCinema(saoLuiz);

        assertEquals(1, auditoriumsSaoLuiz.size());
        assertEquals("Sala 1", auditoriumsSaoLuiz.get(0).getName());
    }

    @Test
    void rejectsDuplicateAuditoriumNameInSameCinema() {
        AuditoriumService service = new AuditoriumService(new InMemoryAuditoriumRepository());
        Cinema saoLuiz = new Cinema("Kinoplex São Luís", "Rua do Catete, 307", "Rio de Janeiro", -22.9265, -43.1765);

        service.register("Sala 1", saoLuiz, Set.of());

        assertThrows(IllegalArgumentException.class, () -> service.register("Sala 1", saoLuiz, Set.of()));
    }

    @Test
    void allowsSameAuditoriumNameInDifferentCinemas() {
        AuditoriumService service = new AuditoriumService(new InMemoryAuditoriumRepository());
        Cinema saoLuiz = new Cinema("Kinoplex São Luís", "Rua do Catete, 307", "Rio de Janeiro", -22.9265, -43.1765);
        Cinema cinemateca = new Cinema("Cinemateca do MAM", "Aterro do Flamengo", "Rio de Janeiro", -22.913, -43.171);

        service.register("Sala 1", saoLuiz, Set.of());
        service.register("Sala 1", cinemateca, Set.of());
    }

    @Test
    void rejectsBlankAuditoriumName() {
        AuditoriumService service = new AuditoriumService(new InMemoryAuditoriumRepository());
        Cinema saoLuiz = new Cinema("Kinoplex São Luís", "Rua do Catete, 307", "Rio de Janeiro", -22.9265, -43.1765);

        assertThrows(IllegalArgumentException.class, () -> service.register("", saoLuiz, Set.of()));
    }

    @Test
    void registersAuditoriumWithTypes() {
        AuditoriumService service = new AuditoriumService(new InMemoryAuditoriumRepository());
        Cinema saoLuiz = new Cinema("Kinoplex São Luís", "Rua do Catete, 307", "Rio de Janeiro", -22.9265, -43.1765);

        service.register("Sala 1", saoLuiz, Set.of(AuditoriumType.VIP, AuditoriumType.XD));

        List<Auditorium> auditoriumsSaoLuiz = service.listByCinema(saoLuiz);
        assertEquals((Set.of(AuditoriumType.XD, AuditoriumType.VIP)), auditoriumsSaoLuiz.get(0).getTypes());

    }

    @Test
    void rejectsAuditoriumWithoutCinema() {
        AuditoriumService service = new AuditoriumService(new InMemoryAuditoriumRepository());


        assertThrows(IllegalArgumentException.class, () -> service.register("Sala 1",null,Set.of()));
    }
}
