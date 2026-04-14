package com.poly.lab5.bai3.entity;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class Student {
    private String id;
    private String name;
    private boolean gender;
    private double mark;
}
