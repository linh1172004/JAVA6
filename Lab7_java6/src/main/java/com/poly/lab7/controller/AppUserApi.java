package com.poly.lab7.controller;

import com.poly.lab7.dao.AppUserDAO;
import com.poly.lab7.entity.AppUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/users")
public class AppUserApi {

    @Autowired
    AppUserDAO dao;

    @GetMapping
    public List<AppUser> findAll() {
        return dao.findAll();
    }

    @GetMapping("/{username}")
    public AppUser findById(@PathVariable String username) {
        return dao.findById(username).orElse(null);
    }

    @PostMapping
    public AppUser create(@RequestBody AppUser user) {
        return dao.save(user);
    }

    @PutMapping("/{username}")
    public AppUser update(@PathVariable String username, @RequestBody AppUser user) {
        user.setUsername(username);
        return dao.save(user);
    }

    @DeleteMapping("/{username}")
    public void delete(@PathVariable String username) {
        dao.deleteById(username);
    }
}
