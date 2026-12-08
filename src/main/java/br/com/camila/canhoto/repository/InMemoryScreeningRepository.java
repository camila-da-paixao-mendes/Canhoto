package br.com.camila.canhoto.repository;

import br.com.camila.canhoto.model.Auditorium;
import br.com.camila.canhoto.model.Screening;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InMemoryScreeningRepository implements ScreeningRepository {

    private final List<Screening> screenings = new ArrayList<>();

    @Override
    public void save(Screening screening) {
        screenings.add(screening);
    }

    @Override
    public Optional<Screening> findByAuditoriumAndStartTime(Auditorium auditorium, LocalDateTime startTime) {
        for (Screening screening : screenings) {
            if (screening.getAuditorium() == auditorium && screening.getStartTime().equals(startTime)) {
                return Optional.of(screening);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Screening> findAll() {
        return List.copyOf(screenings);
    }
}
