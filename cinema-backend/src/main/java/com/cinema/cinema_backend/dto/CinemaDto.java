package com.cinema.cinema_backend.dto;

import java.math.BigDecimal;

public record CinemaDto(
        String cinemaId,
        String cinemaName,
        String phoneNo,
        String state,
        String city,
        String street,
        BigDecimal latitude,
        BigDecimal longitude
) {}