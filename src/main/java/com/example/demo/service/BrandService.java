package com.example.demo.service;

import com.example.demo.dto.BrandDTO;
import com.example.demo.model.Brand;
import com.example.demo.model.User;
import com.example.demo.repository.BrandRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BrandService {
    
    private final BrandRepository brandRepository;
    private final UserRepository userRepository;
    
    @Autowired
    public BrandService(BrandRepository brandRepository, UserRepository userRepository) {
        this.brandRepository = brandRepository;
        this.userRepository = userRepository;
    }
    
    public BrandDTO createBrandProfile(Long userId, BrandDTO brandDTO) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        // Check if user is a brand
        if (user.getRole() != User.UserRole.BRAND) {
            throw new RuntimeException("User is not a brand");
        }
        
        // Check if brand profile already exists
        if (brandRepository.existsByUser(user)) {
            throw new RuntimeException("Brand profile already exists for this user");
        }
        
        // Create new brand profile
        Brand brand = new Brand();
        brand.setUser(user);
        brand.setCompanyName(brandDTO.getCompanyName());
        brand.setIndustry(brandDTO.getIndustry());
        brand.setCompanyWebsite(brandDTO.getCompanyWebsite());
        brand.setCompanyDescription(brandDTO.getCompanyDescription());
        brand.setLocation(brandDTO.getLocation());
        brand.setCompanySize(brandDTO.getCompanySize());
        brand.setFoundingYear(brandDTO.getFoundingYear());
        brand.setTargetAudience(brandDTO.getTargetAudience());
        brand.setCampaignGoals(brandDTO.getCampaignGoals());
        brand.setMarketingBudget(brandDTO.getMarketingBudget());
        brand.setLogoUrl(brandDTO.getLogoUrl());
        brand.setCreatedAt(new Date());
        
        // Save brand profile
        Brand savedBrand = brandRepository.save(brand);
        
        // Return DTO
        return new BrandDTO(savedBrand);
    }
    
    public BrandDTO updateBrandProfile(Long userId, BrandDTO brandDTO) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        // Find existing brand profile
        Brand brand = brandRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Brand profile not found"));
        
        // Update fields
        brand.setCompanyName(brandDTO.getCompanyName());
        brand.setIndustry(brandDTO.getIndustry());
        brand.setCompanyWebsite(brandDTO.getCompanyWebsite());
        brand.setCompanyDescription(brandDTO.getCompanyDescription());
        brand.setLocation(brandDTO.getLocation());
        brand.setCompanySize(brandDTO.getCompanySize());
        brand.setFoundingYear(brandDTO.getFoundingYear());
        brand.setTargetAudience(brandDTO.getTargetAudience());
        brand.setCampaignGoals(brandDTO.getCampaignGoals());
        brand.setMarketingBudget(brandDTO.getMarketingBudget());
        brand.setLogoUrl(brandDTO.getLogoUrl());
        
        // Save updated brand profile
        Brand updatedBrand = brandRepository.save(brand);
        
        // Return DTO
        return new BrandDTO(updatedBrand);
    }
    
    public BrandDTO getBrandProfile(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        // Find brand profile
        Brand brand = brandRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Brand profile not found"));
        
        // Return DTO
        return new BrandDTO(brand);
    }
    
    public List<BrandDTO> getAllBrands() {
        return brandRepository.findAll().stream()
                .map(BrandDTO::new)
                .collect(Collectors.toList());
    }

    /**
     * Get a brand by its ID
     * @param brandId The ID of the brand to retrieve
     * @return The brand or null if not found
     */
    public Brand getBrandById(Long brandId) {
        return brandRepository.findById(brandId).orElse(null);
    }
} 