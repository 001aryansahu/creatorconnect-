package com.example.demo.controller;

import com.example.demo.dto.CampaignDTO;
import com.example.demo.model.Brand;
import com.example.demo.model.Campaign;
import com.example.demo.service.BrandService;
import com.example.demo.service.CampaignService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Controller
public class CampaignController {
    
    private final CampaignService campaignService;
    private final BrandService brandService;
    
    @Autowired
    public CampaignController(CampaignService campaignService, BrandService brandService) {
        this.campaignService = campaignService;
        this.brandService = brandService;
    }
    
    // View endpoints
    @GetMapping("/campaigns")
    public String campaignsPage(Model model) {
        System.out.println("Campaigns page requested");
        
        try {
            // Get all active campaigns
            List<CampaignDTO> campaigns = campaignService.getActiveCampaigns();
            model.addAttribute("campaigns", campaigns);
            System.out.println("Loaded " + campaigns.size() + " campaigns for display");
        } catch (Exception e) {
            // Log the error
            System.out.println("Error loading campaigns: " + e.getMessage());
            e.printStackTrace();
            model.addAttribute("campaigns", Collections.emptyList());
        }
        
        return "campaigns-demo";
    }
    
    @GetMapping("/campaign-details")
    public String campaignDetails(@RequestParam Long id, Model model) {
        System.out.println("Campaign details requested for ID: " + id);
        
        try {
            // Get campaign details
            CampaignDTO campaign = campaignService.getCampaign(id);
            model.addAttribute("campaign", campaign);
            
            // Get brand information if available
            if (campaign.getBrandId() != null) {
                try {
                    // Try to get brand info - this depends on your BrandService implementation
                    Brand brand = brandService.getBrandById(campaign.getBrandId());
                    if (brand != null) {
                        model.addAttribute("brandName", brand.getCompanyName());
                        model.addAttribute("brandCategory", brand.getIndustry());
                    }
                } catch (Exception e) {
                    System.out.println("Error loading brand info: " + e.getMessage());
                    // Don't fail the whole page if brand info can't be loaded
                }
            }
            
            System.out.println("Campaign details loaded successfully for: " + campaign.getCampaignName());
        } catch (Exception e) {
            // Log the error
            System.out.println("Error loading campaign details: " + e.getMessage());
            e.printStackTrace();
            // Don't add campaign to model, the template will handle null
        }
        
        return "campaign-details";
    }
    
    @GetMapping("/campaign/create")
    public String createCampaignPage() {
        System.out.println("Campaign create page requested");
        return "campaign-form";
    }
    
    // Form submission endpoint
    @PostMapping("/campaign-submit")
    public String submitCampaign(
        @RequestParam("name") String name,
        @RequestParam("description") String description,
        @RequestParam("budget") String budget,
        @RequestParam("deadline") String deadline,
        @RequestParam(value = "requirements", required = false) String requirements,
        @RequestParam(value = "image", required = false) MultipartFile image,
        @RequestParam(value = "contentType", required = false) String contentType,
        @RequestParam(value = "platforms", required = false) String[] platforms,
        @RequestParam(value = "tags", required = false) String tags,
        HttpSession session
    ) {
        Long userId = (Long) session.getAttribute("userId");
        String userRole = (String) session.getAttribute("userRole");
        
        System.out.println("Campaign submission received:");
        System.out.println("Name: " + name);
        System.out.println("Description: " + description);
        System.out.println("Budget: " + budget);
        System.out.println("Deadline: " + deadline);
        System.out.println("User ID: " + userId);
        System.out.println("User Role: " + userRole);
        
        if (userId == null || !"BRAND".equals(userRole)) {
            System.out.println("Unauthorized access attempt");
            return "redirect:/login?error=unauthorized";
        }
        
        try {
            // Get brand ID from user ID
            Long brandId = brandService.getBrandProfile(userId).getId();
            System.out.println("Brand ID: " + brandId);
            
            // Create campaign DTO
            CampaignDTO campaignDTO = new CampaignDTO();
            campaignDTO.setCampaignName(name);
            campaignDTO.setCampaignDescription(description);
            campaignDTO.setCampaignBudget(budget);
            campaignDTO.setCampaignDeadline(deadline);
            campaignDTO.setContentRequirements(requirements);
            
            // Handle platforms
            if (platforms != null && platforms.length > 0) {
                StringBuilder platformsStr = new StringBuilder();
                for (int i = 0; i < platforms.length; i++) {
                    platformsStr.append(platforms[i]);
                    if (i < platforms.length - 1) {
                        platformsStr.append(",");
                    }
                }
                campaignDTO.setTargetPlatforms(platformsStr.toString());
                System.out.println("Platforms: " + platformsStr.toString());
            }
            
            campaignDTO.setContentType(contentType);
            campaignDTO.setTags(tags);
            campaignDTO.setStatus(Campaign.CampaignStatus.ACTIVE);
            
            // Handle image upload
            if (image != null && !image.isEmpty()) {
                String imagePath = saveImage(image);
                campaignDTO.setImageUrl(imagePath);
                System.out.println("Image path: " + imagePath);
            }
            
            CampaignDTO createdCampaign = campaignService.createCampaign(brandId, campaignDTO);
            System.out.println("Campaign created with ID: " + createdCampaign.getId());
            
            return "redirect:/campaigns?success=true";
        } catch (Exception e) {
            System.out.println("Error creating campaign: " + e.getMessage());
            e.printStackTrace();
            return "redirect:/campaign/create?error=" + e.getMessage();
        }
    }
    
    // REST API endpoints
    @GetMapping("/api/campaigns")
    @ResponseBody
    public ResponseEntity<List<CampaignDTO>> getAllCampaigns() {
        List<CampaignDTO> campaigns = campaignService.getAllCampaigns();
        return ResponseEntity.ok(campaigns);
    }
    
    @PostMapping("/api/campaigns")
    @ResponseBody
    public ResponseEntity<CampaignDTO> createCampaign(@Valid @RequestBody CampaignDTO campaignDTO, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        String userRole = (String) session.getAttribute("userRole");
        
        if (userId == null || !"BRAND".equals(userRole)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        
        try {
            // Get brand ID from user ID
            Long brandId = brandService.getBrandProfile(userId).getId();
            
            CampaignDTO createdCampaign = campaignService.createCampaign(brandId, campaignDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdCampaign);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
    
    @PutMapping("/api/campaigns/{id}")
    @ResponseBody
    public ResponseEntity<CampaignDTO> updateCampaign(@PathVariable Long id, @Valid @RequestBody CampaignDTO campaignDTO, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        String userRole = (String) session.getAttribute("userRole");
        
        if (userId == null || !"BRAND".equals(userRole)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        
        try {
            // Get brand ID from user ID
            Long brandId = brandService.getBrandProfile(userId).getId();
            
            // Check if campaign belongs to brand
            CampaignDTO existingCampaign = campaignService.getCampaign(id);
            if (!existingCampaign.getBrandId().equals(brandId)) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
            }
            
            CampaignDTO updatedCampaign = campaignService.updateCampaign(id, campaignDTO);
            return ResponseEntity.ok(updatedCampaign);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
    
    @GetMapping("/api/campaigns/{id}")
    @ResponseBody
    public ResponseEntity<CampaignDTO> getCampaign(@PathVariable Long id) {
        try {
            CampaignDTO campaign = campaignService.getCampaign(id);
            return ResponseEntity.ok(campaign);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    
    @GetMapping("/api/campaigns/active")
    @ResponseBody
    public ResponseEntity<List<CampaignDTO>> getActiveCampaigns() {
        List<CampaignDTO> campaigns = campaignService.getActiveCampaigns();
        return ResponseEntity.ok(campaigns);
    }
    
    @GetMapping("/api/campaigns/brand")
    @ResponseBody
    public ResponseEntity<List<CampaignDTO>> getBrandCampaigns(HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        String userRole = (String) session.getAttribute("userRole");
        
        if (userId == null || !"BRAND".equals(userRole)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        
        try {
            // Get brand ID from user ID
            Long brandId = brandService.getBrandProfile(userId).getId();
            
            List<CampaignDTO> campaigns = campaignService.getCampaignsByBrand(brandId);
            return ResponseEntity.ok(campaigns);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
    
    @DeleteMapping("/api/campaigns/{id}")
    @ResponseBody
    public ResponseEntity<Void> deleteCampaign(@PathVariable Long id, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        String userRole = (String) session.getAttribute("userRole");
        
        if (userId == null || !"BRAND".equals(userRole)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        
        try {
            // Get brand ID from user ID
            Long brandId = brandService.getBrandProfile(userId).getId();
            
            // Check if campaign belongs to brand
            CampaignDTO existingCampaign = campaignService.getCampaign(id);
            if (!existingCampaign.getBrandId().equals(brandId)) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
            }
            
            campaignService.deleteCampaign(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
    
    // Helper methods
    private String saveImage(MultipartFile file) throws IOException {
        // Create uploads directory if it doesn't exist
        String uploadDir = "src/main/resources/static/uploads/campaigns";
        Path uploadPath = Paths.get(uploadDir);
        
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }
        
        // Generate unique filename
        String filename = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
        Path filePath = uploadPath.resolve(filename);
        
        // Save file
        Files.copy(file.getInputStream(), filePath);
        
        // Return relative path for database storage
        return "/uploads/campaigns/" + filename;
    }
} 