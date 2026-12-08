package br.com.camila.canhoto.repository;

import br.com.camila.canhoto.model.Auditorium;
import br.com.camila.canhoto.model.Screening;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ScreeningRepository {

    void save(Screening screening);

    Optional<Screening> findByAuditoriumAndStartTime(Auditorium auditorium, LocalDateTime startTime);

    List<Screening> findAll();

}
