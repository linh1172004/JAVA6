package com.poly.lab7.dao;

import com.poly.lab7.entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppUserDAO extends JpaRepository<AppUser, String> {
}
