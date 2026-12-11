package com.cinema.cinema_backend.dto;

public record SeatDto(
        String seatId,
        String hallId,
        String seatNo,
        String seatTypeId,
        String seatTypeName
) {}
