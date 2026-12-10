package br.com.camila.canhoto.service;

import br.com.camila.canhoto.model.Auditorium;
import br.com.camila.canhoto.model.Entry;
import br.com.camila.canhoto.model.Movie;
import br.com.camila.canhoto.model.Screening;
import br.com.camila.canhoto.model.User;
import br.com.camila.canhoto.repository.EntryRepository;
import br.com.camila.canhoto.repository.ScreeningRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class EntryService {
    private static final BigDecimal MIN_RATING = new BigDecimal("0.5");
    private static final BigDecimal MAX_RATING = new BigDecimal("5");
    private static final BigDecimal RATING_STEP = new BigDecimal("0.5");

    private final EntryRepository entryRepository;
    private final ScreeningRepository screeningRepository;

    public EntryService(EntryRepository entryRepository, ScreeningRepository screeningRepository) {
        this.entryRepository = entryRepository;
        this.screeningRepository = screeningRepository;
    }

    public Entry register(User user, Auditorium auditorium, Movie movie, LocalDateTime startTime, String seat, BigDecimal rating, String comment) {
        validateRating(rating);

        if (startTime.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("Digite uma data válida, a sessão não pode ser no futuro");
        }

        Screening screening;
        Optional<Screening> existing = screeningRepository.findByAuditoriumAndStartTime(auditorium, startTime);
        if (existing.isPresent()) {
            screening = existing.get();
            if (screening.getMovie() != movie) {
                throw new IllegalArgumentException("Nessa sala e horário já existe uma sessão de " + screening.getMovie().getTitle() + ".");
            }
        } else {
            screening = new Screening(auditorium, movie, startTime);
            screeningRepository.save(screening);
        }

        if (entryRepository.existsByUserAndScreening(user, screening)) {
            throw new IllegalArgumentException("Esse usuário já cadastrou essa sessão");
        }

        seat = blankToNull(seat);
        comment = blankToNull(comment);

        Entry entry = new Entry(user, screening, seat, rating, comment);
        entryRepository.save(entry);
        return entry;
    }

    public void edit(User user, Entry entry, String seat, BigDecimal rating, String comment) {
        if (entry.getUser() != user) {
            throw new IllegalArgumentException("Esse registro é de outro usuário.");
        }

        validateRating(rating);

        entry.setSeat(blankToNull(seat));
        entry.setRating(rating);
        entry.setComment(blankToNull(comment));
    }

    public List<Entry> listAllEntries() {
        return entryRepository.findAll();
    }

    public List<Screening> listAllScreenings() {
        return screeningRepository.findAll();
    }

    public List<Entry> listByUser(User user) {
        return entryRepository.findByUser(user);
    }


    private void validateRating(BigDecimal rating) {
        if (rating == null) {
            return;
        }
        if (rating.compareTo(MIN_RATING) < 0 || rating.compareTo(MAX_RATING) > 0) {
            throw new IllegalArgumentException("A nota vai de 0,5 a 5.");
        }
        if (rating.remainder(RATING_STEP).compareTo(BigDecimal.ZERO) != 0) {
            throw new IllegalArgumentException("A nota vai de meia em meia estrela (ex.: 3, 3,5, 4).");
        }
    }

    private String blankToNull(String text) {
        if (text != null && text.isBlank()) {
            return null;
        }
        return text;
    }
}
