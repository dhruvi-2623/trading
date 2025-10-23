package com.dhruvi.Trading.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dhruvi.Trading.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
}
