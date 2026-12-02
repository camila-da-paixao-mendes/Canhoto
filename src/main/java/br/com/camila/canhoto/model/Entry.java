package br.com.camila.canhoto.model;

public class Entry {
    private final User user;
    private final Screening screening;
    private final String seat;

    public Entry(User user, Screening screening, String seat) {
        this.user = user;
        this.screening = screening;
        this.seat = seat;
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
}
