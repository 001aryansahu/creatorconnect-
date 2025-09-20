package com.example.demo.dto;

import com.example.demo.model.Campaign;
import java.util.Date;

public class CampaignDTO {
    private Long id;
    private Long brandId;
    private String brandName;
    private String campaignName;
    private String campaignDescription;
    private String campaignObjective;
    private String campaignBudget;
    private String campaignDeadline;
    private String campaignDuration;
    private String contentType;
    private String contentRequirements;
    private String targetAudience;
    private String targetPlatforms;
    private String creatorRequirements;
    private String tags;
    private Campaign.CampaignStatus status;
    private String imageUrl;
    private Date createdAt;
    private Date updatedAt;
    
    // Default constructor
    public CampaignDTO() {
    }
    
    // Constructor from Campaign entity
    public CampaignDTO(Campaign campaign) {
        this.id = campaign.getId();
        this.brandId = campaign.getBrand().getId();
        this.brandName = campaign.getBrand().getCompanyName();
        this.campaignName = campaign.getCampaignName();
        this.campaignDescription = campaign.getCampaignDescription();
        this.campaignObjective = campaign.getCampaignObjective();
        this.campaignBudget = campaign.getCampaignBudget();
        this.campaignDeadline = campaign.getCampaignDeadline();
        this.campaignDuration = campaign.getCampaignDuration();
        this.contentType = campaign.getContentType();
        this.contentRequirements = campaign.getContentRequirements();
        this.targetAudience = campaign.getTargetAudience();
        this.targetPlatforms = campaign.getTargetPlatforms();
        this.creatorRequirements = campaign.getCreatorRequirements();
        this.tags = campaign.getTags();
        this.status = campaign.getStatus();
        this.imageUrl = campaign.getImageUrl();
        this.createdAt = campaign.getCreatedAt();
        this.updatedAt = campaign.getUpdatedAt();
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Long getBrandId() {
        return brandId;
    }
    
    public void setBrandId(Long brandId) {
        this.brandId = brandId;
    }
    
    public String getBrandName() {
        return brandName;
    }
    
    public void setBrandName(String brandName) {
        this.brandName = brandName;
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
    
    public Campaign.CampaignStatus getStatus() {
        return status;
    }
    
    public void setStatus(Campaign.CampaignStatus status) {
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
} 