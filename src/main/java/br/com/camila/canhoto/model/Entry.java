package br.com.camila.canhoto.model;

import java.math.BigDecimal;

public class Entry {
    private final User user;
    private final Screening screening;
    private final String seat;
    private final BigDecimal rating;
    private final String comment;

    public Entry(User user, Screening screening, String seat, BigDecimal rating, String comment) {
        this.user = user;
        this.screening = screening;
        this.seat = seat;
        this.rating = rating;
        this.comment = comment;
    }

    public User getUser() {
        return user;
    }

    public Screening getScreening() {
        return screening;
    }

    public String getSeat() {
        return seat;
    }

    public String getComment() {
        return comment;
    }

    public BigDecimal getRating() {
        return rating;
    }
}
