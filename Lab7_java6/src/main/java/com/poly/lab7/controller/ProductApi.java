package com.poly.lab7.controller;

import com.poly.lab7.dao.ProductDAO;
import com.poly.lab7.entity.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/products")
public class ProductApi {

    @Autowired
    ProductDAO dao;

    @GetMapping
    public List<Product> findAll() {
        return dao.findAll();
    }

    @GetMapping("/{id}")
    public Product findById(@PathVariable String id) {
        return dao.findById(id).orElse(null);
    }

    @PostMapping
    public Product create(@RequestBody Product product) {
        return dao.save(product);
    }

    @PutMapping("/{id}")
    public Product update(@PathVariable String id, @RequestBody Product product) {
        product.setId(id);
        return dao.save(product);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        dao.deleteById(id);
    }
}
