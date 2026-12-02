package br.com.camila.canhoto.service;

import br.com.camila.canhoto.model.Movie;
import br.com.camila.canhoto.repository.InMemoryMovieRepository;
import org.junit.jupiter.api.Test;

import java.time.Year;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MovieServiceTest {

    @Test
    void registersMovie() {
        MovieService service = new MovieService(new InMemoryMovieRepository());

        service.register("Duna", 2021);

        List<Movie> movies = service.listAll();
        assertEquals(1, movies.size());
        assertEquals("Duna", movies.get(0).getTitle());
        assertEquals(2021, movies.get(0).getYear());
    }

    @Test
    void allowsSameTitleWithDifferentYears() {
        MovieService service = new MovieService(new InMemoryMovieRepository());

        service.register("Duna", 1984);
        service.register("Duna", 2021);

        assertEquals(2, service.listAll().size());
    }

    @Test
    void rejectsSameTitleAndYearIgnoringCase() {
        MovieService service = new MovieService(new InMemoryMovieRepository());

        service.register("Duna", 2021);

        assertThrows(IllegalArgumentException.class, () -> service.register("duna", 2021));
    }

    @Test
    void rejectsBlankTitle() {
        MovieService service = new MovieService(new InMemoryMovieRepository());

        assertThrows(IllegalArgumentException.class, () -> service.register("   ", 2021));
    }

    @Test
    void rejectsYearBeforeFirstMovie() {
        MovieService service = new MovieService(new InMemoryMovieRepository());

        assertThrows(IllegalArgumentException.class, () -> service.register("Duna", 1887));
    }

    @Test
    void rejectsYearInTheFuture() {
        MovieService service = new MovieService(new InMemoryMovieRepository());
        int nextYear = Year.now().getValue() + 1;

        assertThrows(IllegalArgumentException.class, () -> service.register("Duna", nextYear));
    }
}
