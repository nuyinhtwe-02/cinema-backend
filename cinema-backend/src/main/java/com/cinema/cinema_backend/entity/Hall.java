package com.cinema.cinema_backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "hall")
@Getter @Setter @NoArgsConstructor
public class Hall {

    @Id
    @Column(name = "hall_id", length = 20)
    private String hallId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cinema_id", nullable = false)
    private Cinema cinema;

    @Column(name = "hall_name", length = 50)
    private String hallName;

    @Column(name = "status", length = 1, columnDefinition = "CHAR(1)")
    private String status;
}
