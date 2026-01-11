package com.animalrescue.rescue.repository;

import com.animalrescue.rescue.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // Custom finder method (optional but useful)
    Optional<User> findByEmail(String email);
}
