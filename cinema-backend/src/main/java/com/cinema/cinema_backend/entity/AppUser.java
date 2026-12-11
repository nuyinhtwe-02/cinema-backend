package com.cinema.cinema_backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="app_user")
@Getter
@Setter
@NoArgsConstructor

public class AppUser {

    @Id
    @Column(name="user_id",length=10)
    private String userId;
    @Column(name="full_name",length = 100)
    private String fullName;
    @Column(name="email",length=50,unique = true)
    private String email;
    @Column(name="phone",length=15)
    private String phone;
    @Column(name="status",length=1)
    private String status;

    @Column(name="password_hash",length=100)
    private String passwordHash;
    @OneToMany(mappedBy = "user")
    private List<UserRoleAssignment> roleAssignmentList = new ArrayList<>();

}
