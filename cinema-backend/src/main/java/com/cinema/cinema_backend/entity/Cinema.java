package com.cinema.cinema_backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "cinema")
@Getter @Setter @NoArgsConstructor
public class Cinema {

    @Id
    @Column(name = "cinema_id", length = 20)
    private String cinemaId;

    @Column(name = "cinema_name", length = 50)
    private String cinemaName;

    @Column(name = "phone_no", length = 15)
    private String phoneNo;

    @Column(name = "state", length = 50)
    private String state;

    @Column(name = "city", length = 50)
    private String city;

    @Column(name = "street", length = 100)
    private String street;

    @Column(name = "latitude", precision = 9, scale = 6)
    private BigDecimal latitude;

    @Column(name = "longitude", precision = 9, scale = 6)
    private BigDecimal longitude;
}