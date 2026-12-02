package br.com.camila.canhoto.service;

import br.com.camila.canhoto.model.Cinema;
import br.com.camila.canhoto.repository.CinemaRepository;

import java.util.List;

public class CinemaService {
    private final CinemaRepository repository;

    public CinemaService(CinemaRepository repository) {
        this.repository = repository;
    }

    public Cinema register(String name, String address, String city, double latitude, double longitude) {
        List<Cinema> cinemas = listAll();
        name = name.trim();
        if (name.isBlank()) {
            throw new IllegalArgumentException("O nome não pode ficar vazio");
        }

        for (Cinema cinema : cinemas) {
            if (cinema.getName().equalsIgnoreCase(name)) {
                throw new IllegalArgumentException("Já existe um cinema com esse nome.");
            }
        }

        Cinema cinema = new Cinema(name, address, city, latitude, longitude);
        repository.save(cinema);
        return cinema;
    }

    public List<Cinema> listAll() {
        return repository.findAll();
    }
}
