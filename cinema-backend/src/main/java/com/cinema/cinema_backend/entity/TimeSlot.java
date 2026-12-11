package com.cinema.cinema_backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalTime;

@Entity
@Table(name = "time_slot")
@Getter @Setter @NoArgsConstructor
public class TimeSlot {

    @Id
    @Column(name = "time_slot_id", length = 4)
    private String timeSlotId;

    @Column(name = "from_time", nullable = false)
    private LocalTime fromTime;

    @Column(name = "to_time", nullable = false)
    private LocalTime toTime;

    @Column(name = "remark", length = 200)
    private String remark;
}