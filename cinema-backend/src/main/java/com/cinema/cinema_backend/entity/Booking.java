package com.cinema.cinema_backend.entity;


import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "booking")
@Getter @Setter @NoArgsConstructor
public class Booking {

    @Id
    @Column(name = "booking_id", length = 12)
    private String bookingId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private AppUser user;

    @Column(name = "booking_date")
    private LocalDateTime bookingDate;

    @Column(name = "booking_status", length = 1, columnDefinition = "CHAR(1)")
    private String bookingStatus;

    @Column(name = "total_amount", precision = 10, scale = 2)
    private BigDecimal totalAmount;

    @Column(name = "booking_type", length = 1, columnDefinition = "CHAR(1)")
    private String bookingType;

    @OneToMany(mappedBy = "booking")
    private List<BookingDetail> details = new ArrayList<>();

    @OneToMany(mappedBy = "booking")
    private List<BookingAddon> addons = new ArrayList<>();

    @OneToMany(mappedBy = "booking")
    private List<Payment> payments = new ArrayList<>();
}
