package com.cinema.cinema_backend.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "id_sequence")
@Getter @Setter @NoArgsConstructor
public class IdSequence {

    @Id
    @Column(name = "seq_key", length = 40)
    private String seqKey;

    @Column(name = "current_value", nullable = false)
    private Long currentValue;
}
