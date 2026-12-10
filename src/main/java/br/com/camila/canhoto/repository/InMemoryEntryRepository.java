package br.com.camila.canhoto.repository;

import br.com.camila.canhoto.model.Entry;
import br.com.camila.canhoto.model.Screening;
import br.com.camila.canhoto.model.User;

import java.util.ArrayList;
import java.util.List;

public class InMemoryEntryRepository implements EntryRepository {

    private final List<Entry> entries = new ArrayList<>();

    @Override
    public void save(Entry entry) {
        entries.add(entry);
    }

    @Override
    public boolean existsByUserAndScreening(User user, Screening screening) {
        for (Entry entry : entries) {
            if (entry.getUser() == user && entry.getScreening() == screening) {
                return true;
            }
        }
        return false;
    }

    @Override
    public List<Entry> findByUser(User user) {
        List<Entry> byUser = new ArrayList<>();
        for (Entry entry : entries) {
            if (entry.getUser() == user) {
                byUser.add(entry);
            }
        }
        return byUser;
    }

    @Override
    public List<Entry> findAll() {
        return List.copyOf(entries);
    }
}
