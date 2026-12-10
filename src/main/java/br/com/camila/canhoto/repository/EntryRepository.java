package br.com.camila.canhoto.repository;

import br.com.camila.canhoto.model.Entry;
import br.com.camila.canhoto.model.Screening;
import br.com.camila.canhoto.model.User;

import java.util.List;

public interface EntryRepository {

    void save(Entry entry);

    boolean existsByUserAndScreening(User user, Screening screening);

    List<Entry> findByUser(User user);

    List<Entry> findAll();

}
