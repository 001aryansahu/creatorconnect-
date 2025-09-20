package com.example.demo.service;

import com.example.demo.dto.CampaignDTO;
import com.example.demo.model.Brand;
import com.example.demo.model.Campaign;
import com.example.demo.repository.BrandRepository;
import com.example.demo.repository.CampaignRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CampaignService {
    
    private final CampaignRepository campaignRepository;
    private final BrandRepository brandRepository;
    
    @Autowired
    public CampaignService(CampaignRepository campaignRepository, BrandRepository brandRepository) {
        this.campaignRepository = campaignRepository;
        this.brandRepository = brandRepository;
    }
    
    public CampaignDTO createCampaign(Long brandId, CampaignDTO campaignDTO) {
        Brand brand = brandRepository.findById(brandId)
                .orElseThrow(() -> new RuntimeException("Brand not found"));
        
        // Create new campaign
        Campaign campaign = new Campaign();
        campaign.setBrand(brand);
        campaign.setCampaignName(campaignDTO.getCampaignName());
        campaign.setCampaignDescription(campaignDTO.getCampaignDescription());
        campaign.setCampaignObjective(campaignDTO.getCampaignObjective());
        campaign.setCampaignBudget(campaignDTO.getCampaignBudget());
        campaign.setCampaignDeadline(campaignDTO.getCampaignDeadline());
        campaign.setCampaignDuration(campaignDTO.getCampaignDuration());
        campaign.setContentType(campaignDTO.getContentType());
        campaign.setContentRequirements(campaignDTO.getContentRequirements());
        campaign.setTargetAudience(campaignDTO.getTargetAudience());
        campaign.setTargetPlatforms(campaignDTO.getTargetPlatforms());
        campaign.setCreatorRequirements(campaignDTO.getCreatorRequirements());
        campaign.setTags(campaignDTO.getTags());
        campaign.setStatus(Campaign.CampaignStatus.ACTIVE);
        campaign.setImageUrl(campaignDTO.getImageUrl());
        campaign.setCreatedAt(new Date());
        
        // Save campaign
        Campaign savedCampaign = campaignRepository.save(campaign);
        
        // Return DTO
        return new CampaignDTO(savedCampaign);
    }
    
    public CampaignDTO updateCampaign(Long campaignId, CampaignDTO campaignDTO) {
        Campaign campaign = campaignRepository.findById(campaignId)
                .orElseThrow(() -> new RuntimeException("Campaign not found"));
        
        // Update fields
        campaign.setCampaignName(campaignDTO.getCampaignName());
        campaign.setCampaignDescription(campaignDTO.getCampaignDescription());
        campaign.setCampaignObjective(campaignDTO.getCampaignObjective());
        campaign.setCampaignBudget(campaignDTO.getCampaignBudget());
        campaign.setCampaignDeadline(campaignDTO.getCampaignDeadline());
        campaign.setCampaignDuration(campaignDTO.getCampaignDuration());
        campaign.setContentType(campaignDTO.getContentType());
        campaign.setContentRequirements(campaignDTO.getContentRequirements());
        campaign.setTargetAudience(campaignDTO.getTargetAudience());
        campaign.setTargetPlatforms(campaignDTO.getTargetPlatforms());
        campaign.setCreatorRequirements(campaignDTO.getCreatorRequirements());
        campaign.setTags(campaignDTO.getTags());
        campaign.setStatus(campaignDTO.getStatus());
        campaign.setImageUrl(campaignDTO.getImageUrl());
        
        // Save updated campaign
        Campaign updatedCampaign = campaignRepository.save(campaign);
        
        // Return DTO
        return new CampaignDTO(updatedCampaign);
    }
    
    public CampaignDTO getCampaign(Long campaignId) {
        Campaign campaign = campaignRepository.findById(campaignId)
                .orElseThrow(() -> new RuntimeException("Campaign not found"));
        
        // Return DTO
        return new CampaignDTO(campaign);
    }
    
    public List<CampaignDTO> getAllCampaigns() {
        return campaignRepository.findAll().stream()
                .map(CampaignDTO::new)
                .collect(Collectors.toList());
    }
    
    public List<CampaignDTO> getCampaignsByBrand(Long brandId) {
        return campaignRepository.findByBrandId(brandId).stream()
                .map(CampaignDTO::new)
                .collect(Collectors.toList());
    }
    
    public List<CampaignDTO> getActiveCampaigns() {
        return campaignRepository.findByStatus(Campaign.CampaignStatus.ACTIVE).stream()
                .map(CampaignDTO::new)
                .collect(Collectors.toList());
    }
    
    public void deleteCampaign(Long campaignId) {
        Campaign campaign = campaignRepository.findById(campaignId)
                .orElseThrow(() -> new RuntimeException("Campaign not found"));
        
        campaignRepository.delete(campaign);
    }
    
    public List<CampaignDTO> getCampaignsByCreatorId(Long creatorId) {
        // For now, return an empty list since we don't have a direct relationship
        // In a real implementation, you would query campaigns that have been assigned to this creator
        return List.of();
    }
} 