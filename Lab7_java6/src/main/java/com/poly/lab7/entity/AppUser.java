package com.poly.lab7.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "AppUsers")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AppUser {
    @Id
    @Column(length = 100)
    private String username;

    @Column(length = 200, nullable = false)
    private String password;

    @Column(length = 200)
    private String fullname;

    @Column(nullable = false)
    private boolean enabled;

    @Column(length = 20, nullable = false)
    private String role; // "USER" hoặc "ADMIN"
}
