package com.cinema.cinema_backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "seat",
        uniqueConstraints = @UniqueConstraint(name = "uq_seat_hall_seat_no",
                columnNames = {"hall_id", "seat_no"}))
public class Seat {

    @EmbeddedId
    private  SeatId id = new SeatId();

    @MapsId(value = "hallId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="hall_id")
    private Hall hall;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="seat_type_id")
     private SeatType seatType;
}
