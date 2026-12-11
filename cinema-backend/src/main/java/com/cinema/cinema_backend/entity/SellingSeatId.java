package com.cinema.cinema_backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;

@Embeddable
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @EqualsAndHashCode
public class SellingSeatId implements Serializable {

    @Column(name = "hall_id", length = 20)
    private String hallId;

    @Column(name = "show_no", length = 10)
    private String showNo;

    @Column(name = "seat_no", length = 3)
    private String seatNo;
}