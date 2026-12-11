package com.cinema.cinema_backend.dto;


import java.math.BigDecimal;

public record BookingSeatDto(
        String showId,
        String seatId,
        String seatNo,
        String seatStatus,
        BigDecimal price
) {}
