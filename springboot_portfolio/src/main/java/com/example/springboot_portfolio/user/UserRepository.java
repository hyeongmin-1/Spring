package com.example.springboot_portfolio.user;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UseUser,Long> {
    Optional<UseUser> findByUsername(String username);
    
} 


