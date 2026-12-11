package com.cinema.cinema_backend.dto;

import java.time.LocalTime;

public record TimeSlotDto(
        String timeSlotId,
        LocalTime fromTime,
        LocalTime toTime
) {}