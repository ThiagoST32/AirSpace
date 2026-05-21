package com.trevisan.AirSpace.Dtos.Travels.Responses;

import com.trevisan.AirSpace.Dtos.AirPort.Response.ResponseAirPortDTO;
import com.trevisan.AirSpace.Models.AirPort.AirPort;
import com.trevisan.AirSpace.Models.Enums.TravelStatus;

public record TravelResponseFlightDTO(Long idTravel, ResponseAirPortDTO airPort, TravelStatus travelStatus) {
}
