package br.com.camila.canhoto.repository;

import br.com.camila.canhoto.model.Movie;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InMemoryMovieRepository implements MovieRepository {

    private final List<Movie> movies = new ArrayList<>();

    @Override
    public void save(Movie movie) {
        movies.add(movie);
    }

    @Override
    public Optional<Movie> findByTitleAndYear(String title, int year) {
        for (Movie movie : movies) {
            if (movie.getTitle().equalsIgnoreCase(title) && movie.getYear() == year) {
                return Optional.of(movie);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Movie> findAll() {
        return List.copyOf(movies);
    }
}
