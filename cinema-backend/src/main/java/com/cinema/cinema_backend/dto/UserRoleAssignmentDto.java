package com.cinema.cinema_backend.dto;


public record UserRoleAssignmentDto(
        String id,
        String userId,
        String userName,
        String roleId,
        String roleName,
        String cinemaId,
        String cinemaName
) {}
