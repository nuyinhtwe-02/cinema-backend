package com.cinema.cinema_backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "user_role_assignment",
        uniqueConstraints = @UniqueConstraint(name = "uq_user_role_cinema",
                columnNames = {"user_id", "role_id", "cinema_id"}))
@Getter @Setter @NoArgsConstructor
public class UserRoleAssignment {

 @Id
 @Column(name = "id", length = 10)
 private String id;

 @ManyToOne(fetch = FetchType.LAZY, optional = false)
 @JoinColumn(name = "user_id", nullable = false)
 private AppUser user;

 @ManyToOne(fetch = FetchType.LAZY, optional = false)
 @JoinColumn(name = "role_id", nullable = false)
 private Role role;

 @ManyToOne(fetch = FetchType.LAZY)
 @JoinColumn(name = "cinema_id")
 private Cinema cinema;

 public UserRoleAssignment(String id, AppUser user, Role role, Cinema cinema) {
  this.id = id;
  this.user = user;
  this.role = role;
  this.cinema = cinema;
 }
}