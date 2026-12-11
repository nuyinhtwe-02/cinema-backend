package com.cinema.cinema_backend.dto;

import java.util.List;

public record UserDto(
        String userId,
        String fullName,
        String email,
        String phone,
        String status,
        List<UserRoleAssignmentDto> roles
) {}
