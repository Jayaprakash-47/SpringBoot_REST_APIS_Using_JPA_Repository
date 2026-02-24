package org.example.springbootdemoapi.service;

import org.example.springbootdemoapi.dao.FlightDao;
import org.example.springbootdemoapi.model.Flight;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class FlightServiceImpl implements FlightService{
    @Autowired
    private FlightDao flightDao;
    @Override
    public Flight save(Flight flight) {
        return flightDao.save(flight);
    }

    @Override
    public void deleteById(int fid) {
        flightDao.deleteById(fid);
    }

    @Override
    public List<Flight> findAll() {
        return flightDao.findAll();
    }

    @Override
    public Flight findById(int fid) {
        return flightDao.findById(fid);
    }

    @Override
    public List<Flight> findBySourceAndDestinationAndDeparture(String source, String destination, String departureDate) {
        return flightDao.findBySourceAndDestinationAndDeparture(source, destination, departureDate);
    }

    @Override
    public Flight update(int id, Flight flight) {
        Flight existing = flightDao.findById(id);
        if (existing != null) {
            existing.setSource(flight.getSource());
            existing.setDestination(flight.getDestination());
            existing.setDepartureDate(flight.getDepartureDate());
        }
        return existing;
    }
}
