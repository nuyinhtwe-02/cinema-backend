package com.cinema.cinema_backend.dto;


import java.math.BigDecimal;
import java.util.List;

public record SeatAvailabilityDto(
        String showId,
        long totalSeats,
        long availableSeats,
        long heldSeats,
        long soldSeats,
        BigDecimal minPrice,
        BigDecimal maxPrice,
        List<SellingSeatDto> seats
) {}