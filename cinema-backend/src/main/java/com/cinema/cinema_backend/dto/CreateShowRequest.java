package com.cinema.cinema_backend.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record CreateShowRequest(
        @NotBlank @Size(max = 20) String hallId,
        @NotBlank @Size(max = 10) String movieId,
        @NotNull @FutureOrPresent LocalDate showDate,
        @NotBlank @Size(max = 4)  String timeSlotId,
        @Size(max = 200)          String remark
) {}
