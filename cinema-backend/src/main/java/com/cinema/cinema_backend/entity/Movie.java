package com.cinema.cinema_backend.entity;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalTime;

@Entity
@Table(name = "movie")
@Getter @Setter @NoArgsConstructor
public class Movie {

    @Id
    @Column(name = "movie_id", length = 10)
    private String movieId;

    @Column(name = "title", length = 200, nullable = false)
    private String title;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "genre_id", nullable = false)
    private Genre genre;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "desc_id")
    private MovieDescription description;

    @Column(name = "actors", length = 200, nullable = false)
    private String actors;

    @Column(name = "director", length = 100, nullable = false)
    private String director;

    @Column(name = "producers", length = 200)
    private String producers;

    /** ISO 639-1 code, e.g. "en", "my". */
    @Column(name = "language", length = 2, columnDefinition = "CHAR(2)")
    private String language;

    @Column(name = "subtitle", length = 2, columnDefinition = "CHAR(2)")
    private String subtitle;

    /** e.g. 02:15:00 for 135 minutes. */
    @Column(name = "duration")
    private LocalTime duration;

    @Column(name = "image_file_path", length = 255)
    private String imageFilePath;

    @Column(name = "status", length = 2)
    private String status;

    @Column(name = "remark", length = 200)
    private String remark;
}
