package com.example.demo.repository;

import com.example.demo.model.Brand;
import com.example.demo.model.Campaign;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CampaignRepository extends JpaRepository<Campaign, Long> {
    List<Campaign> findByBrand(Brand brand);
    List<Campaign> findByBrandId(Long brandId);
    List<Campaign> findByStatus(Campaign.CampaignStatus status);
} 