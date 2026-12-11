package com.cinema.cinema_backend.dto;


import jakarta.validation.constraints.*;

public record CreateMovieRequest(
        @NotBlank @Size(max = 200) String title,
        @NotBlank @Size(max = 4)   String genreId,
        String description,
        @NotBlank @Size(max = 200) String actors,
        @NotBlank @Size(max = 100) String director,
        @Size(max = 200)           String producers,
        @Size(min = 2, max = 2)    String language,
        @Size(min = 2, max = 2)    String subtitle,
        @Positive                  Integer durationMinutes,
        @Size(max = 255)           String imageFilePath,
        @Size(max = 2)             String status,
        @Size(max = 200)           String remark
) {}
