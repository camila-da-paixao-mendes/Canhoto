package br.com.camila.canhoto.repository;

import br.com.camila.canhoto.model.Entry;

import java.util.ArrayList;
import java.util.List;

public class InMemoryEntryRepository implements EntryRepository {

    private final List<Entry> entries = new ArrayList<>();

    @Override
    public void save(Entry entry) {
        entries.add(entry);
    }

    @Override
    public List<Entry> findAll() {
        return List.copyOf(entries);
    }
}
