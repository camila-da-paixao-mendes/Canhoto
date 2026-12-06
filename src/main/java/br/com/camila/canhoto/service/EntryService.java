package br.com.camila.canhoto.service;


import br.com.camila.canhoto.model.*;
import br.com.camila.canhoto.repository.EntryRepository;
import br.com.camila.canhoto.repository.ScreeningRepository;

import java.time.LocalDateTime;
import java.util.List;

public class EntryService {
    private final EntryRepository entryRepository;
    private final ScreeningRepository screeningRepository;

    public EntryService(EntryRepository entryRepository, ScreeningRepository screeningRepository) {
        this.entryRepository = entryRepository;
        this.screeningRepository = screeningRepository;
    }

    public Entry register(User user, Auditorium auditorium, Movie movie, LocalDateTime startTime, String seat) {
        if (startTime.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("Digite uma data válida, a sessão não pode ser no futuro");
        }


        Screening screening = null;                      // ainda não achou nenhuma
        for (Screening existing : screeningRepository.findAll()) {
            if (existing.getAuditorium() == auditorium && existing.getStartTime().equals(startTime)) { //se achar uma sessao dentro do looping do for each que usa a lista de todas as sessoes, que tem o mesmo auditorio e hora de inicio da sessao que est'a sendo registrada ele:

                if (existing.getMovie() != movie) {
                    throw new IllegalArgumentException("Nessa sala e horário já existe uma sessão de " + existing.getMovie().getTitle() + ".");
                }

                screening = existing;                    // se achou: usa essa (screening recebe a sessao que ja existe para prevenir que seja duplicada
            }
        }
        if (screening == null) {                         // não achou nenhuma
            screening = new Screening(auditorium, movie, startTime);
            screeningRepository.save(screening);
        }

        for (Entry entry: entryRepository.findAll()) {
            if (entry.getUser() == user && entry.getScreening() == screening) {
                throw new IllegalArgumentException("Esse usuário já cadastrou essa sessão");
            }
        }



        Entry entry = new Entry(user, screening, seat);
        entryRepository.save(entry);
        return entry;
    }

    public List<Entry> listAllEntries() {
        return entryRepository.findAll();
    }

    public List<Screening> listAllScreenings() {
        return screeningRepository.findAll();
    }


}
