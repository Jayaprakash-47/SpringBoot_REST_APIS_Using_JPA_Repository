package org.example.springbootdemoapi.service;

import org.example.springbootdemoapi.model.Flight;

import java.util.List;

public interface FlightService {
    Flight save(Flight flight);
    void deleteById(int fid);
    List<Flight> findAll();
    Flight findById(int fid);
    List<Flight> findBySourceAndDestinationAndDeparture(String source, String destination, String departureDate);
    Flight update(int id, Flight flight);
}
