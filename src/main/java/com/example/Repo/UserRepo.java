package com.example.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Model.User;

import java.util.Optional;

public interface UserRepo extends JpaRepository<User, Long> {

    // Custom method for login
    Optional<User> findByEmail(String email);
}
