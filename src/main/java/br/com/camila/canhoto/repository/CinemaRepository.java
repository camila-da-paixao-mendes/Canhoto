package br.com.camila.canhoto.repository;

import br.com.camila.canhoto.model.Cinema;

import java.util.List;

public interface CinemaRepository {

    void save(Cinema cinema);

    List<Cinema> findAll();

}
