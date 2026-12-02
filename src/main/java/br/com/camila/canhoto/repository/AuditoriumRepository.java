package br.com.camila.canhoto.repository;

import br.com.camila.canhoto.model.Auditorium;

import java.util.List;

public interface AuditoriumRepository {

    void save(Auditorium auditorium);

    List<Auditorium> findAll();

}
