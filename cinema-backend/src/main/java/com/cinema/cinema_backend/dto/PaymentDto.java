package com.cinema.cinema_backend.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PaymentDto(
        String paymentId,
        String bookingId,
        String method,
        BigDecimal amount,
        LocalDateTime paymentDate
) {}
