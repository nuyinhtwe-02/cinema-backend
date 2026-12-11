package com.cinema.cinema_backend.entity;


import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "booking_addon")
@Getter @Setter @NoArgsConstructor
public class BookingAddon {

    @EmbeddedId
    private BookingAddonId id = new BookingAddonId();

    @MapsId("bookingId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "booking_id")
    private Booking booking;

    @MapsId("packageId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "package_id")
    private FoodPackage foodPackage;

    @Column(name = "quantity")
    private Integer quantity;

    @Column(name = "amount", precision = 10, scale = 2)
    private BigDecimal amount;
}
