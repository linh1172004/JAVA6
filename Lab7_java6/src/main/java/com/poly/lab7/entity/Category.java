package com.poly.lab7.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Categories")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Category {
    @Id
    @Column(length = 50)
    private String id;

    @Column(length = 100, nullable = false)
    private String name;
}
