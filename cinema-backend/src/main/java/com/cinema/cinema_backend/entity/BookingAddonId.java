package com.cinema.cinema_backend.entity;


import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;

@Embeddable
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @EqualsAndHashCode
public class BookingAddonId implements Serializable {

    @Column(name = "booking_id", length = 12)
    private String bookingId;

    @Column(name = "package_id", length = 4)
    private String packageId;
}