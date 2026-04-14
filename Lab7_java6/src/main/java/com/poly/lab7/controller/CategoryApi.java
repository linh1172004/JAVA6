package com.poly.lab7.controller;

import com.poly.lab7.dao.CategoryDAO;
import com.poly.lab7.entity.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/categories")
public class CategoryApi {

    @Autowired
    CategoryDAO dao;

    @GetMapping
    public List<Category> findAll() {
        return dao.findAll();
    }

    @GetMapping("/{id}")
    public Category findById(@PathVariable String id) {
        return dao.findById(id).orElse(null);
    }

    @PostMapping
    public Category create(@RequestBody Category category) {
        return dao.save(category);
    }

    @PutMapping("/{id}")
    public Category update(@PathVariable String id, @RequestBody Category category) {
        category.setId(id);
        return dao.save(category);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        dao.deleteById(id);
    }
}
