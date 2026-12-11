package com.cinema.cinema_backend.dto;


import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import java.util.List;

public record CreateBookingRequest(
        @NotBlank @Size(max = 10) String userId,
        @NotBlank @Size(max = 40) String showId,
        @NotEmpty List<@NotBlank @Size(max = 25) String> seatIds,
        List<@Valid AddonRequest> addons
) {
    public record AddonRequest(
            @NotBlank @Size(max = 4) String packageId,
            @Positive int quantity
    ) {}
}
