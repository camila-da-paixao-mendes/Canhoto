package br.com.camila.canhoto.repository;

import br.com.camila.canhoto.model.Movie;

import java.util.List;

public interface MovieRepository {

    void save(Movie movie);

    List<Movie> findAll();

}
