package com.example.airline.service;


import com.example.airline.dto.request.FlightRequestDTO;
import com.example.airline.dto.response.FlightResponseDTO;

import java.util.List;

public interface FlightService {

    FlightResponseDTO createFlight(FlightRequestDTO flightRequestDTO);

    List<FlightResponseDTO> getAllFlights();

    List<FlightResponseDTO> searchFlights(String departureCity, String arrivalCity);

}