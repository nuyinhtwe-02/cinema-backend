package com.cinema.cinema_backend.dto;

public record MovieSummaryDto(
        String movieId,
        String title,
        String genreName,
        Integer durationMinutes,
        String language,
        String subtitle,
        String imageFilePath,
        String status
) {}