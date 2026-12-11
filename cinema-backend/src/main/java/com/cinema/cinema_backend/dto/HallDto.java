package com.cinema.cinema_backend.dto;



public record HallDto(
        String hallId,
        String hallName,
        String cinemaId,
        String cinemaName,
        String status,
        long totalSeats
) {}
