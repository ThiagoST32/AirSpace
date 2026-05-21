package com.trevisan.AirSpace.Services.FlightsService;

import com.trevisan.AirSpace.Dtos.Flights.Request.RequestRegisterFlightDTO;
import com.trevisan.AirSpace.Dtos.Flights.Response.*;
import com.trevisan.AirSpace.Mappers.FlightMapper;
import com.trevisan.AirSpace.Models.Flights.Flights;
import com.trevisan.AirSpace.Models.Seat.Seat;
import com.trevisan.AirSpace.Repositories.FlightRepository.FlightRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FlightService {

    private final FlightRepository flightRepository;

    @Autowired
    public FlightService(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }

    public ResponseRegisterFlightDTO registerNewFlight(RequestRegisterFlightDTO flightDTO){

        Flights newFlightRequested = new Flights(flightDTO);

        var newFlightPersisted = flightRepository.save(newFlightRequested);

        return FlightMapper.mapToRegisterResponseFromObject(newFlightPersisted);
    }

    public List<ResponseAllFlightsDTO> getAllFlights(){
        return flightRepository.findAll()
                .stream()
                .map(FlightMapper::mapToFlightsFromObject)
                .toList();
    }

    public List<ResponseAvailableFlightsDTO> getAllAvailableFlights(){
        return flightRepository.findByFlightsAvailableTrue()
                .stream()
                .map(FlightMapper::mapToAvailableFlightsFromObject)
                .toList();
    }

    public List<ResponseAllFlightsWithSeatsDTO> getAllFlightsWithSeats(){
        return flightRepository.findAllFlightsWithSeats()
                .stream()
                .map(FlightMapper::mapAllFlightsWithSeats)
                .toList();
    }

    public List<ResponseFlightsWithAvailableSeatsDTO> getAllFlightsAvailableSeats(){
        return flightRepository.findAllFlightsWithAvailableSeats()
                .stream()
                .filter(flight -> flight.getSeat().stream().allMatch(Seat::isSeatAvailable))
                .map(FlightMapper::mapAllFlightsWithAvailableSeats)
                .toList();
    }

    public List<ResponseFlightsWithSeatsByIdDTO> getFlightsWithSeatsById(Long id){
        return flightRepository.findFlightWithSeatsById(id)
                .stream()
                .map(FlightMapper::mapFlightsWithSeatsById)
                .toList();
    }

    public List<ResponseFlightByIdDTO> getFlightsById(Long id){
        return flightRepository.findById(id)
                .stream()
                .map(FlightMapper::mapFlightsById)
                .toList();
    }
}
