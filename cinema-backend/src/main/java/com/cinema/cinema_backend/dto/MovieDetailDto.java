package com.cinema.cinema_backend.dto;


public record MovieDetailDto(
        String movieId,
        String title,
        GenreDto genre,
        String description,
        String actors,
        String director,
        String producers,
        String language,
        String subtitle,
        Integer durationMinutes,
        String imageFilePath,
        String status,
        String remark
) {}
