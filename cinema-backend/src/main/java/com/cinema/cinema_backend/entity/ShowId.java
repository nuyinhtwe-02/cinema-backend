package com.cinema.cinema_backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
@EqualsAndHashCode

public class ShowId implements Serializable {

    @Column(name="hall_id",length = 20)
    private String hallId;
    @Column(name="show_no",length = 10)
    private String showNo;
}
