package com.example.demo.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "campaigns")
public class Campaign {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "brand_id", nullable = false)
    private Brand brand;
    
    @Column(name = "campaign_name", nullable = false)
    private String campaignName;
    
    @Column(name = "campaign_description", columnDefinition = "TEXT")
    private String campaignDescription;
    
    @Column(name = "campaign_objective")
    private String campaignObjective;
    
    @Column(name = "campaign_budget")
    private String campaignBudget;
    
    @Column(name = "campaign_deadline")
    private String campaignDeadline;
    
    @Column(name = "campaign_duration")
    private String campaignDuration;
    
    @Column(name = "content_type")
    private String contentType;
    
    @Column(name = "content_requirements", columnDefinition = "TEXT")
    private String contentRequirements;
    
    @Column(name = "target_audience")
    private String targetAudience;
    
    @Column(name = "target_platforms")
    private String targetPlatforms;
    
    @Column(name = "creator_requirements", columnDefinition = "TEXT")
    private String creatorRequirements;
    
    @Column
    private String tags;
    
    @Column
    @Enumerated(EnumType.STRING)
    private CampaignStatus status;
    
    @Column(name = "image_url")
    private String imageUrl;
    
    @Column(name = "created_at")
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdAt;
    
    @Column(name = "updated_at")
    @Temporal(TemporalType.TIMESTAMP)
    private Date updatedAt;
    
    public enum CampaignStatus {
        DRAFT, ACTIVE, PAUSED, COMPLETED, CANCELLED
    }
    
    // Default constructor
    public Campaign() {
    }
    
    // Constructor with fields
    public Campaign(Brand brand, String campaignName, String campaignDescription) {
        this.brand = brand;
        this.campaignName = campaignName;
        this.campaignDescription = campaignDescription;
        this.status = CampaignStatus.DRAFT;
        this.createdAt = new Date();
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Brand getBrand() {
        return brand;
    }
    
    public void setBrand(Brand brand) {
        this.brand = brand;
    }
    
    public String getCampaignName() {
        return campaignName;
    }
    
    public void setCampaignName(String campaignName) {
        this.campaignName = campaignName;
    }
    
    public String getCampaignDescription() {
        return campaignDescription;
    }
    
    public void setCampaignDescription(String campaignDescription) {
        this.campaignDescription = campaignDescription;
    }
    
    public String getCampaignObjective() {
        return campaignObjective;
    }
    
    public void setCampaignObjective(String campaignObjective) {
        this.campaignObjective = campaignObjective;
    }
    
    public String getCampaignBudget() {
        return campaignBudget;
    }
    
    public void setCampaignBudget(String campaignBudget) {
        this.campaignBudget = campaignBudget;
    }
    
    public String getCampaignDeadline() {
        return campaignDeadline;
    }
    
    public void setCampaignDeadline(String campaignDeadline) {
        this.campaignDeadline = campaignDeadline;
    }
    
    public String getCampaignDuration() {
        return campaignDuration;
    }
    
    public void setCampaignDuration(String campaignDuration) {
        this.campaignDuration = campaignDuration;
    }
    
    public String getContentType() {
        return contentType;
    }
    
    public void setContentType(String contentType) {
        this.contentType = contentType;
    }
    
    public String getContentRequirements() {
        return contentRequirements;
    }
    
    public void setContentRequirements(String contentRequirements) {
        this.contentRequirements = contentRequirements;
    }
    
    public String getTargetAudience() {
        return targetAudience;
    }
    
    public void setTargetAudience(String targetAudience) {
        this.targetAudience = targetAudience;
    }
    
    public String getTargetPlatforms() {
        return targetPlatforms;
    }
    
    public void setTargetPlatforms(String targetPlatforms) {
        this.targetPlatforms = targetPlatforms;
    }
    
    public String getCreatorRequirements() {
        return creatorRequirements;
    }
    
    public void setCreatorRequirements(String creatorRequirements) {
        this.creatorRequirements = creatorRequirements;
    }
    
    public String getTags() {
        return tags;
    }
    
    public void setTags(String tags) {
        this.tags = tags;
    }
    
    public CampaignStatus getStatus() {
        return status;
    }
    
    public void setStatus(CampaignStatus status) {
        this.status = status;
    }
    
    public String getImageUrl() {
        return imageUrl;
    }
    
    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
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