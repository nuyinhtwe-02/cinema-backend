package com.cinema.cinema_backend.dto;


import jakarta.validation.constraints.*;

public record CreateUserRequest(
        @NotBlank @Size(max = 100)              String fullName,
        @NotBlank @Email @Size(max = 100)       String email,
        @Size(max = 15)                         String phone,
        @NotBlank @Size(min = 8, max = 72)      String password
) {}