package br.com.camila.canhoto.repository;

import br.com.camila.canhoto.model.Auditorium;

import java.util.ArrayList;
import java.util.List;

public class InMemoryAuditoriumRepository implements AuditoriumRepository {

    private final List<Auditorium> auditoriums = new ArrayList<>();

    @Override
    public void save(Auditorium auditorium) {
        auditoriums.add(auditorium);
    }

    @Override
    public List<Auditorium> findAll() {
        return List.copyOf(auditoriums);
    }
}
