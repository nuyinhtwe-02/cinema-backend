package com.cinema.cinema_backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateHallRequest(
        @NotBlank @Size(max = 20) String cinemaId,
        @NotBlank @Size(max = 50) String hallName
) {}
