package com.example.airline.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookingRequestDTO {
    private Long userId;
    private Long flightId;
    private String seatNumber;
}