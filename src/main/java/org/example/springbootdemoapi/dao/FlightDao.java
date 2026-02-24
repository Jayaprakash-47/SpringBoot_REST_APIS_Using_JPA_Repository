package org.example.springbootdemoapi.dao;

import org.example.springbootdemoapi.model.Flight;

import java.util.List;

public interface FlightDao {
    Flight save(Flight flight);
    void deleteById(int fid);
    List<Flight> findAll();
    Flight findById(int fid);
    List<Flight> findBySourceAndDestinationAndDeparture(String source, String destination, String departureDate);
    Flight update(int id, Flight flight);
}
