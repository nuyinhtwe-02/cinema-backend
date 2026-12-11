package com.cinema.cinema_backend.dto;
import java.math.BigDecimal;

public record FoodItemDto(
        String foodItemId,
        String foodName,
        BigDecimal price
) {}
