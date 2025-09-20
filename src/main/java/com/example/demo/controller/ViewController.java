package com.example.demo.controller;

import com.example.demo.dto.CampaignDTO;
import com.example.demo.dto.CreatorDTO;
import com.example.demo.service.CampaignService;
import com.example.demo.service.CreatorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Controller
public class ViewController {
    
    private final CreatorService creatorService;
    private final CampaignService campaignService;
    
    @Autowired
    public ViewController(CreatorService creatorService, CampaignService campaignService) {
        this.creatorService = creatorService;
        this.campaignService = campaignService;
    }
    
  

    @GetMapping("/")
    public String index() {
        return "index";
    }
    
    @GetMapping("/login")
    public String indexx() {
        return "indexx";
    }
    @GetMapping("/buy")
    public String pricing() {
        return "pricing";
    }

    @GetMapping("/signup")
    public String signup() {
        return "signup";
    }
    
    @GetMapping("/brand-profile")
    public String brandProfile() {
        return "brand-profile";
    }
    
    @GetMapping("/creator-profile")
    public String creatorProfile() {
        return "creator-profile";
    }
    
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        try {
            // Get all creators for brands to view
            List<CreatorDTO> creators = creatorService.getAllCreators();
            model.addAttribute("creators", creators);
            System.out.println("Loaded " + creators.size() + " creators for dashboard");
            
            // Get active campaigns for creators to view
            List<CampaignDTO> campaigns = campaignService.getActiveCampaigns();
            model.addAttribute("campaigns", campaigns);
            System.out.println("Loaded " + campaigns.size() + " campaigns for dashboard");
        } catch (Exception e) {
            // Log the error
            System.out.println("Error loading data for dashboard: " + e.getMessage());
            e.printStackTrace();
            model.addAttribute("creators", Collections.emptyList());
            model.addAttribute("campaigns", Collections.emptyList());
        }
        return "dashboard";
    }
    
    @GetMapping("/profile")
    public String viewProfile(@RequestParam(required = false) Long id, Model model) {
        System.out.println("Profile page requested for creator ID: " + id);
        
        // If no ID provided, redirect to dashboard
        if (id == null) {
            System.out.println("No ID provided, redirecting to dashboard");
            return "redirect:/dashboard";
        }
        
        try {
            // Get creator profile directly by creator ID
            List<CreatorDTO> allCreators = creatorService.getAllCreators();
            System.out.println("Found " + allCreators.size() + " creators");
            
            CreatorDTO creator = null;
            for (CreatorDTO c : allCreators) {
                if (c.getId().equals(id)) {
                    creator = c;
                    break;
                }
            }
            
            if (creator == null) {
                System.out.println("Creator not found with ID: " + id);
                model.addAttribute("creator", null);
                return "profile";
            }
            
            System.out.println("Creator found: " + creator.getNickname());
            model.addAttribute("creator", creator);
            
            // Process portfolio images if available
            if (creator.getPortfolioImages() != null && !creator.getPortfolioImages().isEmpty()) {
                List<String> portfolioImages = Arrays.asList(creator.getPortfolioImages().split(","));
                model.addAttribute("portfolioImages", portfolioImages);
                System.out.println("Portfolio images: " + portfolioImages.size());
            } else {
                model.addAttribute("portfolioImages", Collections.emptyList());
            }
            
            // Get past campaigns for this creator
            try {
                List<CampaignDTO> pastCampaigns = campaignService.getCampaignsByCreatorId(id);
                model.addAttribute("pastCampaigns", pastCampaigns);
                System.out.println("Past campaigns: " + pastCampaigns.size());
            } catch (Exception e) {
                // If campaigns can't be loaded, just use an empty list
                model.addAttribute("pastCampaigns", Collections.emptyList());
                System.out.println("Error loading campaigns: " + e.getMessage());
            }
        } catch (Exception e) {
            // Log the error
            System.out.println("Error loading profile: " + e.getMessage());
            e.printStackTrace();
            
            // Set creator to null so the template can show an error message
            model.addAttribute("creator", null);
        }
        
        // Always return the profile template, which will handle the null creator case
        return "profile";
    }
    
    @GetMapping("/campaign-form")
    public String campaignForm() {
        System.out.println("Campaign form page requested");
        return "campaign-form";
    }
} 