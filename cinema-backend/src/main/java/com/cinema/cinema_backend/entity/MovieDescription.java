package com.cinema.cinema_backend.entity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "movie_description")
@Getter @Setter @NoArgsConstructor
public class MovieDescription {

    @Id
    @Column(name = "desc_id", length = 10)
    private String descId;

    @Column(name = "description_text", columnDefinition = "TEXT")
    private String text;
}
