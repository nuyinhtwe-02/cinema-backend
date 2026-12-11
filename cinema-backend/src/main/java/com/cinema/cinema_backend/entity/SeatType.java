package com.cinema.cinema_backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name="seat_type")
@Getter
@Setter
@NoArgsConstructor
public class SeatType {

    @Id
    @Column(name="seat_type_id",length=4,columnDefinition = "CHAR(1)s")
    private String seatTypeId;
    @Column(name="type_name",length=30)
    private String typeName;
    @Column(name="head_count",columnDefinition = "TINYINT UNSIGNED")
    private Short heatCount;
    @Column(name="price")
    private Integer price;
}
