package com.cinema.cinema_backend.dto;


import java.time.LocalDate;
import java.time.LocalTime;

public record ShowtimeDto(
        String showId,
        String movieId,
        String movieTitle,
        String cinemaId,
        String cinemaName,
        String city,
        String hallId,
        String hallName,
        LocalDate showDate,
        LocalTime startTime,
        LocalTime endTime,
        long totalSeats,
        long seatsLeft
) {}