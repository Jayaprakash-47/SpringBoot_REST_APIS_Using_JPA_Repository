package org.example.springbootdemoapi.controller;

import org.example.springbootdemoapi.model.Flight;
import org.example.springbootdemoapi.service.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/flights")
public class FlightController {
    private final FlightService flightService;

    public FlightController(FlightService flightService) {
        this.flightService = flightService;
    }

    @PostMapping("/add")
    public Flight addOneFlight(@RequestBody Flight flight)
    {
        return flightService.save(flight);
    }
    
    @PostMapping("/add/{fid}/{source}/{destination}/{departureDate}")
    public Flight addFlight(@PathVariable int fid, @PathVariable String source, @PathVariable String destination, @PathVariable String departureDate)
    {
        return flightService.save(new Flight(fid, source, destination, departureDate));
    }
    
    @DeleteMapping("/remove/{id}")
    public void removeFlight(@PathVariable int id){
         flightService.deleteById(id);
    }

    @GetMapping("/findAll")
    public List<Flight> getAllFlights(){
        return flightService.findAll();
    }
    
    @GetMapping("/find/{id}")
    public Flight getFlightById(@PathVariable int id)
    {
        return flightService.findById(id);
    }
    
    @GetMapping("/findBySourceAndDestinationAndDepDate/{source}/{destination}/{departureDate}")
    public List<Flight> getFlightByDetails(@PathVariable String source,@PathVariable String destination,@PathVariable String departureDate){
        return flightService.findBySourceAndDestinationAndDeparture(source, destination, departureDate);
    }
    
    @PutMapping("/update/{id}")
    public Flight updateFlightById(@PathVariable int id, @RequestBody Flight flight){
        return flightService.update(id, flight);
    }
}
