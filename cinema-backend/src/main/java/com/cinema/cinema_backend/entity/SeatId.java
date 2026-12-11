package com.cinema.cinema_backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class SeatId implements Serializable {
    @Column(name="seat_no",length=30)
    private  String seatNo;
    @Column(name="hall_id",length=20)
    private String hallId;
}
