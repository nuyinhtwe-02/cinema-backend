package com.cinema.cinema_backend.dto;


import java.math.BigDecimal;
import java.util.List;

public record FoodPackageDto(
        String packageId,
        String packageName,
        BigDecimal price,
        List<PackageItemDto> items
) {}
