package org.example.springbootdemoapi.dao;

import org.example.springbootdemoapi.model.Flight;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Component
public class FlightDaoImpl implements FlightDao{
    private List<Flight> flights = new ArrayList<>();
    
    @Override
    public Flight save(Flight flight) {
        flights.add(flight);
        return flight;
    }

    @Override
    public void deleteById(int fid) {
        Iterator<Flight> it= flights.iterator();
        while(it.hasNext()){
            Flight f=it.next();
            if(f.getFid()==fid){
                it.remove();
                return;
            }
        }
    }

    @Override
    public List<Flight> findAll() {
        return new ArrayList<>(flights);
    }

    @Override
    public Flight findById(int fid) {
//        for(Flight f : flights) {
//            if(f.getFid()==fid){
//                return f;
//            }
//        }
//        return null;
        return flights.stream().filter(f->f.getFid()==fid).toList().get(0);
    }

    @Override
    public List<Flight> findBySourceAndDestinationAndDeparture(String source, String destination, String departureDate) {
        List<Flight> result = new ArrayList<>();
        for(Flight f : flights) {
            if(f.getSource() != null && f.getSource().equals(source) && 
               f.getDestination() != null && f.getDestination().equals(destination) && 
               f.getDepartureDate() != null && f.getDepartureDate().equals(departureDate)) {
                result.add(f);
            }
        }
        return result;
    }

    @Override
    public Flight update(int id, Flight flight) {
        Flight existing = findById(id);
        if (existing != null) {
            existing.setSource(flight.getSource());
            existing.setDestination(flight.getDestination());
            existing.setDepartureDate(flight.getDepartureDate());
        }
        return existing;
    }
}
