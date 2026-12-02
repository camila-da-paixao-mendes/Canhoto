package br.com.camila.canhoto.model;

import java.util.Set;

public class Auditorium {
    private final String name;
    private final Cinema cinema;
    private final Set<AuditoriumType> types;

    public Auditorium(String name, Cinema cinema, Set<AuditoriumType> types) {
        this.name = name;
        this.cinema = cinema;
        this.types = Set.copyOf(types);
    }

    public String getName() {
        return name;
    }

    public Cinema getCinema() {
        return cinema;
    }

    public Set<AuditoriumType> getTypes() {
        return types;
    }
}
