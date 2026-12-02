package br.com.camila.canhoto.repository;

import br.com.camila.canhoto.model.Screening;

import java.util.List;

public interface ScreeningRepository {

    void save(Screening screening);

    List<Screening> findAll();

}
