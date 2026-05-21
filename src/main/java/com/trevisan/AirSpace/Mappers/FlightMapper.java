package com.trevisan.AirSpace.Mappers;

import com.trevisan.AirSpace.Dtos.AirPort.Response.ResponseAirPortDTO;
import com.trevisan.AirSpace.Dtos.Flights.Response.*;
import com.trevisan.AirSpace.Dtos.Seat.SeatResponseFlightDTO;
import com.trevisan.AirSpace.Dtos.Travels.Responses.TravelResponseFlightDTO;
import com.trevisan.AirSpace.Models.Flights.Flights;
import com.trevisan.AirSpace.Models.Seat.Seat;
import com.trevisan.AirSpace.Models.Travels.Travels;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class FlightMapper {
    
    public static ResponseRegisterFlightDTO mapToRegisterResponseFromObject(Flights flights){
        return new ResponseRegisterFlightDTO(
                flights.getFlightId(),
                flights.getDepartureTime(),
                flights.getArrivalTime(),
                flights.getFlightNumber(),
                flights.getFlightsClass(),
                flights.getFlightsStatus(),
                flights.isFlightsAvailable(),
                mapToTravelsResponseFromObject(flights.getTravels())
        );
    }

    public static ResponseAvailableFlightsDTO mapToAvailableFlightsFromObject(Flights flights){
        return new ResponseAvailableFlightsDTO(
                flights.getFlightId(),
                flights.getDepartureTime(),
                flights.getArrivalTime(),
                flights.getFlightNumber(),
                flights.getFlightsClass(),
                flights.getFlightsStatus(),
                flights.isFlightsAvailable(),
                mapToSeatResponseFromObject(flights.getSeat())
        );
    }

    public static ResponseAllFlightsDTO mapToFlightsFromObject(Flights flights){
        return new ResponseAllFlightsDTO(
                flights.getFlightId(),
                flights.getDepartureTime(),
                flights.getArrivalTime(),
                flights.getFlightNumber(),
                flights.getFlightsClass(),
                flights.getFlightsStatus(),
                flights.isFlightsAvailable(),
                mapToSeatResponseFromObject(flights.getSeat()),
                mapToTravelsResponseFromObject(flights.getTravels())
        );
    }

    public static ResponseAllFlightsWithSeatsDTO mapAllFlightsWithSeats(Flights flights){
        return new ResponseAllFlightsWithSeatsDTO(
                flights.getFlightId(),
                flights.getDepartureTime(),
                flights.getArrivalTime(),
                flights.getFlightNumber(),
                flights.getFlightsClass(),
                flights.getFlightsStatus(),
                flights.isFlightsAvailable(),
                mapToSeatResponseFromObject(flights.getSeat())
        );
    }

    public static ResponseFlightsWithAvailableSeatsDTO mapAllFlightsWithAvailableSeats(Flights flights){
        return new ResponseFlightsWithAvailableSeatsDTO(
                flights.getFlightId(),
                flights.getDepartureTime(),
                flights.getArrivalTime(),
                flights.getFlightNumber(),
                flights.getFlightsClass(),
                flights.getFlightsStatus(),
                flights.isFlightsAvailable(),
                mapToSeatResponseFromObject(flights.getSeat())
        );
    }

    public static ResponseFlightsWithSeatsByIdDTO mapFlightsWithSeatsById(Flights flights){
        return new ResponseFlightsWithSeatsByIdDTO(
                flights.getFlightId(),
                flights.getDepartureTime(),
                flights.getArrivalTime(),
                flights.getFlightNumber(),
                flights.getFlightsClass(),
                flights.getFlightsStatus(),
                flights.isFlightsAvailable(),
                mapToSeatResponseFromObject(flights.getSeat())
        );
    }

    public static ResponseFlightByIdDTO mapFlightsById(Flights flights){
        return new ResponseFlightByIdDTO(
                flights.getFlightId(),
                flights.getDepartureTime(),
                flights.getArrivalTime(),
                flights.getFlightNumber(),
                flights.getFlightsClass(),
                flights.getFlightsStatus(),
                flights.isFlightsAvailable(),
                mapToSeatResponseFromObject(flights.getSeat())
        );
    }

    public static List<SeatResponseFlightDTO> mapToSeatResponseFromObject(List<Seat> seats){
        return seats.stream()
                .map(seat -> new SeatResponseFlightDTO(
                        seat.getSeatId(),
                        seat.getSeatNumber(),
                        seat.getSeatType(),
                        seat.isSeatAvailable(),
                        seat.getSeatValue()
                )).collect(Collectors.toList());
    }

    public static List<TravelResponseFlightDTO> mapToTravelsResponseFromObject(List<Travels> travels){
        return travels.stream()
                .map( travel -> new TravelResponseFlightDTO(
                        travel.getTravelId(),
                        new ResponseAirPortDTO(
                                travel.getAirPortTravel().getName(),
                                travel.getAirPortTravel().getIataCode(),
                                travel.getAirPortTravel().getCountry(),
                                travel.getAirPortTravel().getCity()
                        ),
                        travel.getTravelStatus()
                )).collect(Collectors.toList());
    }
}
