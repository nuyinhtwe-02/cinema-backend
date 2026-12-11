package com.cinema.cinema_backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="role")
@Getter
@Setter
@NoArgsConstructor

public class Role {
    @Id
    @Column(name="role_id",length=20)
    private String roleId;
    @Column(name="role_name",length=50,nullable = false)
    private String roleName;
}
