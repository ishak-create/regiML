package com.example.regiml.dao;

import com.example.regiml.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserDao extends JpaRepository<User, String> {
    boolean existsByEmail(String email);
}
