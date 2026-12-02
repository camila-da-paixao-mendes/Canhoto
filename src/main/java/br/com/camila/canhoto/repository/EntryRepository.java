package br.com.camila.canhoto.repository;

import br.com.camila.canhoto.model.Entry;

import java.util.List;

public interface EntryRepository {

    void save(Entry entry);

    List<Entry> findAll();

}
