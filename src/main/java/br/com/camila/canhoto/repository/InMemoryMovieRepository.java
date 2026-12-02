package br.com.camila.canhoto.repository;

import br.com.camila.canhoto.model.Movie;

import java.util.ArrayList;
import java.util.List;

public class InMemoryMovieRepository implements MovieRepository {

    private final List<Movie> movies = new ArrayList<>();

    @Override
    public void save(Movie movie) {
        movies.add(movie);
    }

    @Override
    public List<Movie> findAll() {
        return List.copyOf(movies);
    }
}
