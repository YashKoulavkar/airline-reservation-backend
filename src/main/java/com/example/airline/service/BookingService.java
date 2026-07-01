package com.example.airline.service;

import com.example.airline.dto.request.BookingRequestDTO;
import com.example.airline.dto.response.BookingResponseDTO;
import java.util.List;

public interface BookingService {
    BookingResponseDTO bookFlight(BookingRequestDTO bookingRequestDTO);
    List<BookingResponseDTO> getUserBookings(Long userId);
    void cancelBooking(Long bookingId);
}