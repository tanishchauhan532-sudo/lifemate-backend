package com.lifemate.backend.repository;

import com.lifemate.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    // Spring automatically translates this method name into a "SELECT * FROM users WHERE email = ?" SQL query
    Optional<User> findByEmail(String email);
}