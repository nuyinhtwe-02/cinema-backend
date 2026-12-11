package com.cinema.cinema_backend.dto;


import java.math.BigDecimal;

public record BookingAddonDto(
        String packageId,
        String packageName,
        Integer quantity,
        BigDecimal amount
) {}
