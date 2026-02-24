package org.example.springbootdemoapi.model;

public class Flight {
    private int fid;
    private String source;
    private String destination;
    private String departureDate;

    public Flight() {
    }

    public Flight(int fid, String source, String destination, String departureDate) {
        this.fid = fid;
        this.source = source;
        this.destination = destination;
        this.departureDate = departureDate;
    }

    public int getFid() {
        return fid;
    }

    public void setFid(int fid) {
        this.fid = fid;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getDepartureDate() {
        return departureDate;
    }

    public void setDepartureDate(String departureDate) {
        this.departureDate = departureDate;
    }
}
