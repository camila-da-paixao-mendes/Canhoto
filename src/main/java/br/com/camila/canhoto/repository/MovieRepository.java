package br.com.camila.canhoto.repository;

import br.com.camila.canhoto.model.Movie;

import java.util.List;
import java.util.Optional;

public interface MovieRepository {

    void save(Movie movie);

    Optional<Movie> findByTitleAndYear(String title, int year);

    List<Movie> findAll();

}
