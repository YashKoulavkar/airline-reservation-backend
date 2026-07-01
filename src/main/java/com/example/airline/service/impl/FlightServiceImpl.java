package com.example.airline.service.impl;

import com.example.airline.dto.request.FlightRequestDTO;
import com.example.airline.dto.response.FlightResponseDTO;
import com.example.airline.entity.Flight;
import com.example.airline.repository.FlightRepository;
import com.example.airline.service.FlightService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FlightServiceImpl implements FlightService {


    private final FlightRepository flightRepository;

    public FlightServiceImpl(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }

    @Override
    public FlightResponseDTO createFlight(FlightRequestDTO dto) {
        // Implementation for creating a flight
       // DTO -> Entity
        Flight flight = new Flight();
        flight.setFlightNumber(dto.getFlightNumber());
        flight.setDepartureCity(dto.getDepartureCity());
        flight.setArrivalCity(dto.getArrivalCity());
        flight.setDepartureTime(dto.getDepartureTime());
        flight.setAvailableSeats(dto.getAvailableSeats());
        flight.setPrice(dto.getPrice());

        Flight savedFlight = flightRepository.save(flight);
        return mapToResponseDTO(savedFlight);
    }

    @Override
    public List<FlightResponseDTO> getAllFlights() {
        // Implementation for List of  a flight
        return flightRepository.findAll().stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<FlightResponseDTO> searchFlights(String departureCity, String arrivalCity) {
        // Implementation for searching flights based on departure and arrival cities
        return flightRepository.findByDepartureCityAndArrivalCity(departureCity, arrivalCity).stream()
                .map(this:: mapToResponseDTO)
                .collect(Collectors.toList());
    }

    // Helper method to convert Entity -> Response DTO
    private FlightResponseDTO mapToResponseDTO(Flight flight) {
        FlightResponseDTO dto = new FlightResponseDTO();
        dto.setId(flight.getId());
        dto.setFlightNumber(flight.getFlightNumber());
        dto.setDepartureCity(flight.getDepartureCity());
        dto.setArrivalCity(flight.getArrivalCity());
        dto.setDepartureTime(flight.getDepartureTime());
        dto.setAvailableSeats(flight.getAvailableSeats());
        dto.setPrice(flight.getPrice());
        return dto;
    }
}
