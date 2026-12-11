package com.cinema.cinema_backend.dto;


import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TicketDto(
        String ticketNo,
        String bookingId,
        String userId,
        LocalDateTime ticketDate,
        BigDecimal totalAmount
) {}