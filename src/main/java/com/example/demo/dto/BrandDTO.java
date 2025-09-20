package com.example.demo.dto;

import com.example.demo.model.Brand;
import java.util.Date;

public class BrandDTO {
    private Long id;
    private Long userId;
    private String companyName;
    private String industry;
    private String companyWebsite;
    private String companyDescription;
    private String location;
    private Integer companySize;
    private Integer foundingYear;
    private String targetAudience;
    private String campaignGoals;
    private String marketingBudget;
    private String logoUrl;
    private Date createdAt;
    private Date updatedAt;
    
    // Default constructor
    public BrandDTO() {
    }
    
    // Constructor from Brand entity
    public BrandDTO(Brand brand) {
        this.id = brand.getId();
        this.userId = brand.getUser().getId();
        this.companyName = brand.getCompanyName();
        this.industry = brand.getIndustry();
        this.companyWebsite = brand.getCompanyWebsite();
        this.companyDescription = brand.getCompanyDescription();
        this.location = brand.getLocation();
        this.companySize = brand.getCompanySize();
        this.foundingYear = brand.getFoundingYear();
        this.targetAudience = brand.getTargetAudience();
        this.campaignGoals = brand.getCampaignGoals();
        this.marketingBudget = brand.getMarketingBudget();
        this.logoUrl = brand.getLogoUrl();
        this.createdAt = brand.getCreatedAt();
        this.updatedAt = brand.getUpdatedAt();
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Long getUserId() {
        return userId;
    }
    
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    
    public String getCompanyName() {
        return companyName;
    }
    
    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }
    
    public String getIndustry() {
        return industry;
    }
    
    public void setIndustry(String industry) {
        this.industry = industry;
    }
    
    public String getCompanyWebsite() {
        return companyWebsite;
    }
    
    public void setCompanyWebsite(String companyWebsite) {
        this.companyWebsite = companyWebsite;
    }
    
    public String getCompanyDescription() {
        return companyDescription;
    }
    
    public void setCompanyDescription(String companyDescription) {
        this.companyDescription = companyDescription;
    }
    
    public String getLocation() {
        return location;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }
    
    public Integer getCompanySize() {
        return companySize;
    }
    
    public void setCompanySize(Integer companySize) {
        this.companySize = companySize;
    }
    
    public Integer getFoundingYear() {
        return foundingYear;
    }
    
    public void setFoundingYear(Integer foundingYear) {
        this.foundingYear = foundingYear;
    }
    
    public String getTargetAudience() {
        return targetAudience;
    }
    
    public void setTargetAudience(String targetAudience) {
        this.targetAudience = targetAudience;
    }
    
    public String getCampaignGoals() {
        return campaignGoals;
    }
    
    public void setCampaignGoals(String campaignGoals) {
        this.campaignGoals = campaignGoals;
    }
    
    public String getMarketingBudget() {
        return marketingBudget;
    }
    
    public void setMarketingBudget(String marketingBudget) {
        this.marketingBudget = marketingBudget;
    }
    
    public String getLogoUrl() {
        return logoUrl;
    }
    
    public void setLogoUrl(String logoUrl) {
        this.logoUrl = logoUrl;
    }
    
    public Date getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }
    
    public Date getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }
} 