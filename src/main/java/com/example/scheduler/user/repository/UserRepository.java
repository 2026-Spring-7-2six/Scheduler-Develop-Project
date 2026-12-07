package com.example.scheduler.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.scheduler.user.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {
    boolean existsByEmail(String email);
}
