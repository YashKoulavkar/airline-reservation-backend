package com.example.airline.service.impl;

import com.example.airline.dto.request.BookingRequestDTO;
import com.example.airline.dto.response.BookingResponseDTO;
import com.example.airline.entity.Booking;
import com.example.airline.entity.Flight;
import com.example.airline.entity.User;
import com.example.airline.exception.ResourceNotFoundException;
import com.example.airline.repository.BookingRepository;
import com.example.airline.repository.FlightRepository;
import com.example.airline.repository.UserRepository;
import com.example.airline.service.BookingService;
import com.example.airline.service.SmsService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final FlightRepository flightRepository;
    private final SmsService smsService;

    public BookingServiceImpl(BookingRepository bookingRepository, UserRepository userRepository,
                              FlightRepository flightRepository, SmsService smsService) {
        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
        this.flightRepository = flightRepository;
        this.smsService = smsService;
    }

    @Override
    @Transactional // Ensures atomicity: if seat reduction or save fails, everything rolls back!
    public BookingResponseDTO bookFlight(BookingRequestDTO dto) {
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + dto.getUserId()));

        Flight flight = flightRepository.findById(dto.getFlightId())
                .orElseThrow(() -> new ResourceNotFoundException("Flight not found with ID: " + dto.getFlightId()));

        // Core business logic check
        if (flight.getAvailableSeats() <= 0) {
            throw new RuntimeException("Booking failed: No seats available on this flight.");
        }

        // Deduct seat from inventory
        flight.setAvailableSeats(flight.getAvailableSeats() - 1);
        flightRepository.save(flight);

        // Assemble booking entity
        Booking booking = new Booking();
        booking.setUser(user);
        booking.setFlight(flight);
        booking.setSeatNumber(dto.getSeatNumber());
        booking.setStatus("CONFIRMED");
        booking.setBookingTime(LocalDateTime.now());

        Booking savedBooking = bookingRepository.save(booking);

        // Send SMS confirmation text dynamically using the user's phone number
        String smsMessage = String.format(
                "Hi %s, your booking for flight %s from %s to %s is CONFIRMED. Seat: %s.",
                user.getName(), flight.getFlightNumber(), flight.getDepartureCity(), flight.getArrivalCity(), booking.getSeatNumber()
        );
        smsService.sendSms(user.getPhone(), smsMessage);

        return mapToResponseDTO(savedBooking);
    }

    @Override
    public List<BookingResponseDTO> getUserBookings(Long userId) {
        return bookingRepository.findByUserId(userId).stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void cancelBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking record not found with ID: " + bookingId));

        if ("CANCELLED".equals(booking.getStatus())) {
            throw new RuntimeException("Booking is already cancelled.");
        }

        // Refund the seat back to the flight inventory
        Flight flight = booking.getFlight();
        flight.setAvailableSeats(flight.getAvailableSeats() + 1);
        flightRepository.save(flight);

        booking.setStatus("CANCELLED");
        bookingRepository.save(booking);

        // Send cancellation SMS alert back to the passenger
        String smsMessage = String.format(
                "Hi %s, your booking for flight %s has been successfully CANCELLED.",
                booking.getUser().getName(), booking.getFlight().getFlightNumber()
        );
        smsService.sendSms(booking.getUser().getPhone(), smsMessage);
    }

    // Helper method to flatten Entity -> Response DTO
    private BookingResponseDTO mapToResponseDTO(Booking booking) {
        BookingResponseDTO dto = new BookingResponseDTO();
        dto.setId(booking.getId());
        dto.setUserId(booking.getUser().getId());
        dto.setPassengerName(booking.getUser().getName());
        dto.setFlightNumber(booking.getFlight().getFlightNumber());
        dto.setDepartureCity(booking.getFlight().getDepartureCity());
        dto.setArrivalCity(booking.getFlight().getArrivalCity());
        dto.setDepartureTime(booking.getFlight().getDepartureTime());
        dto.setSeatNumber(booking.getSeatNumber());
        dto.setStatus(booking.getStatus());
        dto.setBookingTime(booking.getBookingTime());
        return dto;
    }
}