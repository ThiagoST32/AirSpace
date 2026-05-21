package com.trevisan.AirSpace.Dtos.Flights.Response;

import com.trevisan.AirSpace.Dtos.Seat.SeatResponseFlightDTO;
import com.trevisan.AirSpace.Dtos.Travels.Responses.TravelResponseFlightDTO;
import com.trevisan.AirSpace.Models.Enums.FlightClass;
import com.trevisan.AirSpace.Models.Enums.FlightStatus;
import com.trevisan.AirSpace.Models.Travels.Travels;

import java.time.OffsetDateTime;
import java.util.List;

public record ResponseAllFlightsDTO(
        Long id,
        OffsetDateTime departureTime,
        OffsetDateTime arrivalTime,
        int flightNumber,
        FlightClass flightsClass,
        FlightStatus flightStatus,
        boolean flightAvailable,
        List<SeatResponseFlightDTO> seat,
        List<TravelResponseFlightDTO> travels) {}
