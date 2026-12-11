package com.cinema.cinema_backend.dto;


import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record CreateCinemaRequest(
        @NotBlank @Size(max = 50)  String cinemaName,
        @Size(max = 15)            String phoneNo,
        @NotBlank @Size(max = 50)  String state,
        @NotBlank @Size(max = 50)  String city,
        @Size(max = 100)           String street,
        @DecimalMin("-90.0")  @DecimalMax("90.0")  BigDecimal latitude,
        @DecimalMin("-180.0") @DecimalMax("180.0") BigDecimal longitude
) {}