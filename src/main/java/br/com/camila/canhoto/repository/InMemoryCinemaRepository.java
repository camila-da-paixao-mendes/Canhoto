package br.com.camila.canhoto.repository;

import br.com.camila.canhoto.model.Cinema;

import java.util.ArrayList;
import java.util.List;

public class InMemoryCinemaRepository implements CinemaRepository {

    private final List<Cinema> cinemas = new ArrayList<>();

    @Override
    public void save(Cinema cinema) {
        cinemas.add(cinema);
    }

    @Override
    public List<Cinema> findAll() {
        return List.copyOf(cinemas);
    }
}
