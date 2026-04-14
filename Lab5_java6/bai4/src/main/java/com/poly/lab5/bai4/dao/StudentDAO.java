package com.poly.lab5.bai4.dao;

import com.poly.lab5.bai4.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentDAO extends JpaRepository<Student, String> {
}
