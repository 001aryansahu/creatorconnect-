package com.example.demo.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "brands")
public class Brand {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @Column(name = "company_name", nullable = false)
    private String companyName;
    
    @Column(nullable = false)
    private String industry;
    
    @Column(name = "company_website")
    private String companyWebsite;
    
    @Column(name = "company_description", columnDefinition = "TEXT")
    private String companyDescription;
    
    @Column
    private String location;
    
    @Column(name = "company_size")
    private Integer companySize;
    
    @Column(name = "founding_year")
    private Integer foundingYear;
    
    @Column(name = "target_audience")
    private String targetAudience;
    
    @Column(name = "campaign_goals", columnDefinition = "TEXT")
    private String campaignGoals;
    
    @Column(name = "marketing_budget")
    private String marketingBudget;
    
    @Column(name = "logo_url")
    private String logoUrl;
    
    @Column(name = "created_at")
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdAt;
    
    @Column(name = "updated_at")
    @Temporal(TemporalType.TIMESTAMP)
    private Date updatedAt;
    
    // Default constructor
    public Brand() {
    }
    
    // Constructor with fields
    public Brand(User user, String companyName, String industry) {
        this.user = user;
        this.companyName = companyName;
        this.industry = industry;
        this.createdAt = new Date();
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public User getUser() {
        return user;
    }
    
    public void setUser(User user) {
        this.user = user;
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
    
    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = new Date();
    }
} 