package br.com.camila.canhoto.model;

import java.time.LocalDateTime;

public class Screening {
    private final Auditorium auditorium;
    private final Movie movie;
    private final LocalDateTime startTime;

    public Screening(Auditorium auditorium, Movie movie, LocalDateTime startTime) {
        this.auditorium = auditorium;
        this.movie = movie;
        this.startTime = startTime;
    }

    public Auditorium getAuditorium() {
        return auditorium;
    }

    public Movie getMovie() {
        return movie;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }
}
