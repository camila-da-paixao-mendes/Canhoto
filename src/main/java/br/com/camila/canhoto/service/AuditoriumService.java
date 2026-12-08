package br.com.camila.canhoto.service;

import br.com.camila.canhoto.model.Auditorium;
import br.com.camila.canhoto.model.AuditoriumType;
import br.com.camila.canhoto.model.Cinema;
import br.com.camila.canhoto.repository.AuditoriumRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class AuditoriumService {
    private final AuditoriumRepository repository;

    public AuditoriumService(AuditoriumRepository repository) {
        this.repository = repository;
    }

    public void register(String name, Cinema cinema, Set<AuditoriumType> types) {
        List<Auditorium> auditoriums = listAll();
        name = name.trim();
        if (name.isBlank()) {
            throw new IllegalArgumentException("O nome não pode ficar vazio");
        }

        if(cinema == null) {
            throw new IllegalArgumentException("A sala precisa de um cinema");
        }

        for (Auditorium auditorium : auditoriums) {
            if (auditorium.getName().equalsIgnoreCase(name) && auditorium.getCinema().equals(cinema)) {
                throw new IllegalArgumentException("Já existe uma sala com esse nome nesse Cinema");
            }
        }
        Auditorium auditorium = new Auditorium(name, cinema, types);
        repository.save(auditorium);
    }

    public List<Auditorium> listAll() {
        return repository.findAll();
    }

    public List<Auditorium> listByCinema(Cinema cinema) {
        List<Auditorium> auditoriums = listAll();
        List<Auditorium> byCinema = new ArrayList<>();
        for (Auditorium auditorium : auditoriums) {
            if (auditorium.getCinema() == cinema) {
                byCinema.add(auditorium);
            }
        }

        return byCinema;
    }
}
