package br.com.camila.canhoto.model;

public enum AuditoriumType {
    IMAX("IMAX"),
    XD("XD"),
    VIP("VIP"),
    FOUR_DX("4DX");

    private final String label;

    AuditoriumType(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
