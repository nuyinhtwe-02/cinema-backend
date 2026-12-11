package com.cinema.cinema_backend.entity;


import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;

@Embeddable
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @EqualsAndHashCode
public class PackageDetailId implements Serializable {

    @Column(name = "package_id", length = 4)
    private String packageId;

    @Column(name = "food_item_id", length = 5)
    private String foodItemId;
}