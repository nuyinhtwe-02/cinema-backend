package com.cinema.cinema_backend.dto;

import java.math.BigDecimal;

public record SeatTypeDto(
        String seatTypeId,
        String typeName,
        Short headCount,
        BigDecimal price
) {}
