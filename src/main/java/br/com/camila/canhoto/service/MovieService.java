package br.com.camila.canhoto.service;

import br.com.camila.canhoto.model.Movie;
import br.com.camila.canhoto.repository.MovieRepository;

import java.time.Year;
import java.util.List;
import java.util.Optional;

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

        if (repository.findByTitleAndYear(title, year).isPresent()) {
            throw new IllegalArgumentException("Esse filme já está cadastrado.");
        }

        Movie movie = new Movie(title, year);
        repository.save(movie);
        return movie;
    }

    public Movie findOrRegister(String title, int year) {
        Optional<Movie> existing = repository.findByTitleAndYear(title.trim(), year);
        if (existing.isPresent()) {
            return existing.get();
        }
        return register(title, year);
    }

    public List<Movie> listAll() {
        return repository.findAll();
    }
}
