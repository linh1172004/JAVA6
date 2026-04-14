package com.poly.lab7.dao;

import com.poly.lab7.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductDAO extends JpaRepository<Product, String> {
    List<Product> findByCategoryId(String categoryId);
}
