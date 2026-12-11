package com.cinema.cinema_backend.dto;


import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record BookingDto(
        String bookingId,
        String userId,
        LocalDateTime bookingDate,
        String bookingStatus,
        String bookingType,
        BigDecimal totalAmount,
        List<BookingSeatDto> seats,
        List<BookingAddonDto> addons
) {}
