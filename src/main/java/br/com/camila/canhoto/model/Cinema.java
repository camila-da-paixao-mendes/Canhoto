package br.com.camila.canhoto.model;

public class Cinema {
    private final String name;
    private final String address;
    private final String city;
    private final double latitude;
    private final double longitude;

    public Cinema(String name, String address, String city, double latitude, double longitude) {
        this.name = name;
        this.address = address;
        this.city = city;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public String getName() {
        return name;
    }

    public double getLongitude() {
        return longitude;
    }

    public String getCity() {
        return city;
    }

    public String getAddress() {
        return address;
    }

    public double getLatitude() {
        return latitude;
    }
}
