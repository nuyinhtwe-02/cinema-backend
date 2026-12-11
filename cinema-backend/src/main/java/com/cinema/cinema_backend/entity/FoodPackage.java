package com.cinema.cinema_backend.entity;


import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "food_package")
@Getter @Setter @NoArgsConstructor
public class FoodPackage {

    @Id
    @Column(name = "package_id", length = 4)
    private String packageId;

    @Column(name = "package_name", length = 100)
    private String packageName;

    @Column(name = "price", precision = 10, scale = 2)
    private BigDecimal price;

    @OneToMany(mappedBy = "foodPackage")
    private List<PackageDetail> items = new ArrayList<>();
}
