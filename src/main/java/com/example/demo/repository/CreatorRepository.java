package com.example.demo.repository;

import com.example.demo.model.Creator;
import com.example.demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CreatorRepository extends JpaRepository<Creator, Long> {
    Optional<Creator> findByUser(User user);
    Optional<Creator> findByUserId(Long userId);
    boolean existsByUser(User user);
} 