package com.example.airline.repository;

import com.example.airline.entity.Flight;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FlightRepository extends JpaRepository<Flight, Long> {

    // Custom query to search flights by route
    List<Flight> findByDepartureCityAndArrivalCity(String departureCity, String arrivalCity);

    // Custom query to find a flight by its unique flight number
    Flight findByFlightNumber(String flightNumber);
}
