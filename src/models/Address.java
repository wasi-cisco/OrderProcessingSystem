package models;

public class Address {
    private String city;
    private int distance;

    public Address(String city, int distance) {
        this.city = city;
        this.distance = distance;
    }

    public String getCity() { return city; }
    public int getDistance() { return distance; }
}
