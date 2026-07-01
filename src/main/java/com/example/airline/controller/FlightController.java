package com.example.airline.controller;

import com.example.airline.dto.request.FlightRequestDTO;
import com.example.airline.dto.response.FlightResponseDTO;
import com.example.airline.service.FlightService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/flights")
public class FlightController {

    private final FlightService flightService;

    public FlightController(FlightService flightService) {
        this.flightService = flightService;
    }

    @PostMapping
    public ResponseEntity<FlightResponseDTO> createFlight(@RequestBody FlightRequestDTO flightRequestDTO) {
        return new ResponseEntity<>(flightService.createFlight(flightRequestDTO), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<FlightResponseDTO>> getAllFlights() {
        return ResponseEntity.ok(flightService.getAllFlights());
    }

    @GetMapping("/search")
    public ResponseEntity<List<FlightResponseDTO>> searchFlights(
            @RequestParam String departureCity,
            @RequestParam String arrivalCity) {
        return ResponseEntity.ok(flightService.searchFlights(departureCity, arrivalCity));
    }
}