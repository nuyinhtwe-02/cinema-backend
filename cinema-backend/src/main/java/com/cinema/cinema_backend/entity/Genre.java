package com.cinema.cinema_backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "genre")
@Getter @Setter @NoArgsConstructor
public class Genre {

    @Id
    @Column(name = "genre_id", length = 4)
    private String genreId;

    @Column(name = "genre_name", length = 50, nullable = false)
    private String genreName;
}