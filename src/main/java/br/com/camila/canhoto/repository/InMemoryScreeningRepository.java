package br.com.camila.canhoto.repository;

import br.com.camila.canhoto.model.Screening;

import java.util.ArrayList;
import java.util.List;

public class InMemoryScreeningRepository implements ScreeningRepository {

    private final List<Screening> screenings = new ArrayList<>();

    @Override
    public void save(Screening screening) {
        screenings.add(screening);
    }

    @Override
    public List<Screening> findAll() {
        return List.copyOf(screenings);
    }
}
