package br.com.camila.canhoto.service;

import br.com.camila.canhoto.model.Movie;
import br.com.camila.canhoto.repository.MovieRepository;

import java.time.Year;
import java.util.List;

public class MovieService {
    private static final int FIRST_MOVIE_YEAR = 1888;

    private final MovieRepository repository;

    public MovieService(MovieRepository repository) {
        this.repository = repository;
    }

    public Movie register(String title, int year) {
        title = title.trim();
        if (title.isBlank()) {
            throw new IllegalArgumentException("O título não pode ficar vazio");
        }

        int currentYear = Year.now().getValue();
        if (year < FIRST_MOVIE_YEAR || year > currentYear) {
            throw new IllegalArgumentException("O ano precisa estar entre " + FIRST_MOVIE_YEAR + " e " + currentYear + ".");
        }

        for (Movie movie : listAll()) {
            if (movie.getTitle().equalsIgnoreCase(title) && movie.getYear() == year) {
                throw new IllegalArgumentException("Esse filme já está cadastrado.");
            }
        }

        Movie movie = new Movie(title, year);
        repository.save(movie);
        return movie;
    }

    public List<Movie> listAll() {
        return repository.findAll();
    }
}
