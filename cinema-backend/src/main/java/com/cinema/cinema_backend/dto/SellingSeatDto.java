package com.cinema.cinema_backend.dto;


import java.math.BigDecimal;

public record SellingSeatDto(
        String seatId,
        String seatNo,
        String seatTypeId,
        String seatTypeName,
        Short headCount,
        BigDecimal price,
        String status
) {}
