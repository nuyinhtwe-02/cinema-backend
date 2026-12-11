package com.cinema.cinema_backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "package_detail")
@Getter @Setter @NoArgsConstructor
public class PackageDetail {

    @EmbeddedId
    private PackageDetailId id = new PackageDetailId();

    @MapsId("packageId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "package_id")
    private FoodPackage foodPackage;

    @MapsId("foodItemId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "food_item_id")
    private FoodItem foodItem;

    @Column(name = "quantity")
    private Integer quantity;
}
