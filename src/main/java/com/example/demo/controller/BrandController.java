package com.example.demo.controller;
import com.example.demo.dto.BrandDTO;
import com.example.demo.service.BrandService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/brands")
public class BrandController {
    
    private final BrandService brandService;
    
    @Autowired
    public BrandController(BrandService brandService) {
        this.brandService = brandService;
    }
    
    @PostMapping
    public ResponseEntity<BrandDTO> createBrandProfile(@Valid @RequestBody BrandDTO brandDTO, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        String userRole = (String) session.getAttribute("userRole");
        
        if (userId == null || !"BRAND".equals(userRole)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        
        try {
            BrandDTO createdBrand = brandService.createBrandProfile(userId, brandDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdBrand);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
    
    @PostMapping(value = "/profile", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<BrandDTO> createBrandProfileWithFile(
            @RequestParam("companyName") String companyName,
            @RequestParam("industry") String industry,
            @RequestParam(value = "companyWebsite", required = false) String companyWebsite,
            @RequestParam(value = "companyDescription", required = false) String companyDescription,
            @RequestParam(value = "location", required = false) String location,
            @RequestParam(value = "companySize", required = false) Integer companySize,
            @RequestParam(value = "foundingYear", required = false) Integer foundingYear,
            @RequestParam(value = "targetAudience", required = false) String targetAudience,
            @RequestParam(value = "campaignGoals", required = false) String campaignGoals,
            @RequestParam(value = "marketingBudget", required = false) String marketingBudget,
            @RequestParam(value = "logo", required = false) MultipartFile logo,
            HttpSession session) {
        
        Long userId = (Long) session.getAttribute("userId");
        String userRole = (String) session.getAttribute("userRole");
        
        if (userId == null || !"BRAND".equals(userRole)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        
        try {
            // Create brand DTO from form data
            BrandDTO brandDTO = new BrandDTO();
            brandDTO.setCompanyName(companyName);
            brandDTO.setIndustry(industry);
            brandDTO.setCompanyWebsite(companyWebsite);
            brandDTO.setCompanyDescription(companyDescription);
            brandDTO.setLocation(location);
            brandDTO.setCompanySize(companySize);
            brandDTO.setFoundingYear(foundingYear);
            brandDTO.setTargetAudience(targetAudience);
            brandDTO.setCampaignGoals(campaignGoals);
            brandDTO.setMarketingBudget(marketingBudget);
            
            // Handle logo upload
            if (logo != null && !logo.isEmpty()) {
                String logoPath = saveImage(logo);
                brandDTO.setLogoUrl(logoPath);
            }
            
            BrandDTO createdBrand = brandService.createBrandProfile(userId, brandDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdBrand);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
    
    @PutMapping
    public ResponseEntity<BrandDTO> updateBrandProfile(@Valid @RequestBody BrandDTO brandDTO, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        String userRole = (String) session.getAttribute("userRole");
        
        if (userId == null || !"BRAND".equals(userRole)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        
        try {
            BrandDTO updatedBrand = brandService.updateBrandProfile(userId, brandDTO);
            return ResponseEntity.ok(updatedBrand);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
    
    @GetMapping("/profile")
    public ResponseEntity<BrandDTO> getBrandProfile(HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        String userRole = (String) session.getAttribute("userRole");
        
        if (userId == null || !"BRAND".equals(userRole)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        
        try {
            BrandDTO brandDTO = brandService.getBrandProfile(userId);
            return ResponseEntity.ok(brandDTO);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    
    @GetMapping("/{userId}")
    public ResponseEntity<BrandDTO> getBrandProfileById(@PathVariable Long userId) {
        try {
            BrandDTO brandDTO = brandService.getBrandProfile(userId);
            return ResponseEntity.ok(brandDTO);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    
    @GetMapping
    public ResponseEntity<List<BrandDTO>> getAllBrands() {
        List<BrandDTO> brands = brandService.getAllBrands();
        return ResponseEntity.ok(brands);
    }
    
    // Helper method to save uploaded image
    private String saveImage(MultipartFile file) throws IOException {
        // Create uploads directory if it doesn't exist
        String uploadDir = "src/main/resources/static/uploads";
        Path uploadPath = Paths.get(uploadDir);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }
        
        // Generate unique filename
        String filename = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
        Path filePath = uploadPath.resolve(filename);
        
        // Save file
        Files.copy(file.getInputStream(), filePath);
        
        // Return relative path for storage in database
        return "/uploads/" + filename;
    }
} 