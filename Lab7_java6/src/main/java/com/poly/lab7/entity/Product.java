package com.poly.lab7.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "Products")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {
    @Id
    @Column(length = 50)
    private String id;

    @Column(length = 200, nullable = false)
    private String name;

    @Column(nullable = false)
    private double price;

    @Column(nullable = false)
    private LocalDate date;

    @Column(length = 50, nullable = false)
    private String categoryId;
}
