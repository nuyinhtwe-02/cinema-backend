package com.cinema.cinema_backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AssignRoleRequest(
        @NotBlank @Size(max = 10) String userId,
        @NotBlank @Size(max = 20) String roleId,
        @Size(max = 20)           String cinemaId
) {}
