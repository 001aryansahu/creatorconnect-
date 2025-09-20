package com.example.demo.repository;

import com.example.demo.model.Brand;
import com.example.demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BrandRepository extends JpaRepository<Brand, Long> {
    Optional<Brand> findByUser(User user);
    Optional<Brand> findByUserId(Long userId);
    boolean existsByUser(User user);
} 