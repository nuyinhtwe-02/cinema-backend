package com.cinema.cinema_backend.entity;

import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class UserRoleAssignmentId implements Serializable {

    private String userId;
    private String roleId;
    private String cinemaId;
}
