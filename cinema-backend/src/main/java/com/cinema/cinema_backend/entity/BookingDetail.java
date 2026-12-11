package com.cinema.cinema_backend.entity;


import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "booking_detail")
@Getter @Setter @NoArgsConstructor
public class BookingDetail {

    @EmbeddedId
    private BookingDetailId id = new BookingDetailId();

    @MapsId("bookingId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "booking_id")
    private Booking booking;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumns({
            @JoinColumn(name = "hall_id", referencedColumnName = "hall_id", insertable = false, updatable = false),
            @JoinColumn(name = "show_no", referencedColumnName = "show_no", insertable = false, updatable = false),
            @JoinColumn(name = "seat_no", referencedColumnName = "seat_no", insertable = false, updatable = false)
    })
    private SellingSeat sellingSeat;

    @Column(name = "seat_status", length = 1, columnDefinition = "CHAR(1)")
    private String seatStatus;

    @Column(name = "price", precision = 10, scale = 2)
    private BigDecimal price;
}