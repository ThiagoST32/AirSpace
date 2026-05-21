package com.trevisan.AirSpace.Dtos.Flights.Response;

import com.trevisan.AirSpace.Dtos.Travels.Responses.TravelResponseFlightDTO;
import com.trevisan.AirSpace.Models.Enums.FlightClass;
import com.trevisan.AirSpace.Models.Enums.FlightStatus;

import java.time.OffsetDateTime;
import java.util.List;

public record ResponseRegisterFlightDTO(Long id,
                                        OffsetDateTime departureTime,
                                        OffsetDateTime arrivalTime,
                                        int flightNumber,
                                        FlightClass flightsClass,
                                        FlightStatus flightStatus,
                                        boolean flightAvailable,
                                        List<TravelResponseFlightDTO> travels) {
}
