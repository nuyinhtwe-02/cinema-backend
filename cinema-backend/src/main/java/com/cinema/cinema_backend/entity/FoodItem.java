package com.cinema.cinema_backend.entity;


import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "food_item")
@Getter @Setter @NoArgsConstructor
public class FoodItem {

    @Id
    @Column(name = "food_item_id", length = 5)
    private String foodItemId;

    @Column(name = "food_name", length = 100)
    private String foodName;

    @Column(name = "price", precision = 10, scale = 2)
    private BigDecimal price;
}