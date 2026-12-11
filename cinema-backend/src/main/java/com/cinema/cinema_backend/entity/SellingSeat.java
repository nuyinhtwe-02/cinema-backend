package com.cinema.cinema_backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;


@Entity
@Table(name = "selling_seat")
@Getter @Setter @NoArgsConstructor
public class SellingSeat {

    @EmbeddedId
    private SellingSeatId id = new SellingSeatId();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumns({
            @JoinColumn(name = "hall_id", referencedColumnName = "hall_id", insertable = false, updatable = false),
            @JoinColumn(name = "show_no", referencedColumnName = "show_no", insertable = false, updatable = false)
    })
    private Show show;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumns({
            @JoinColumn(name = "seat_no", referencedColumnName = "seat_no", insertable = false, updatable = false),
            @JoinColumn(name = "hall_id", referencedColumnName = "hall_id", insertable = false, updatable = false)
    })
    private Seat seat;

    @Column(name = "price", precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name = "status", length = 1, columnDefinition = "CHAR(1)")
    private String status;

    @Version
    @Column(name = "version", nullable = false)
    private Integer version;
}
