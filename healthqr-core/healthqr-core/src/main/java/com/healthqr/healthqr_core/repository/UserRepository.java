package com.healthqr.healthqr_core.repository;

import com.healthqr.healthqr_core.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
//import.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
