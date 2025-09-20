package com.example.demo.controller;

import com.example.demo.dto.CreatorDTO;
import com.example.demo.service.CreatorService;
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
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/creators")
public class CreatorController {
    
    private final CreatorService creatorService;
    
    @Autowired
    public CreatorController(CreatorService creatorService) {
        this.creatorService = creatorService;
    }
    
    @PostMapping
    public ResponseEntity<CreatorDTO> createCreatorProfile(@Valid @RequestBody CreatorDTO creatorDTO, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        String userRole = (String) session.getAttribute("userRole");
        
        if (userId == null || !"CREATOR".equals(userRole)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        
        try {
            CreatorDTO createdCreator = creatorService.createCreatorProfile(userId, creatorDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdCreator);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
    
    @PostMapping(value = "/profile", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<CreatorDTO> createCreatorProfileWithFile(
            @RequestParam("nickname") String nickname,
            @RequestParam("category") String category,
            @RequestParam(value = "website", required = false) String website,
            @RequestParam(value = "bio", required = false) String bio,
            @RequestParam(value = "instagramHandle", required = false) String instagramHandle,
            @RequestParam(value = "instagramFollowers", required = false) Integer instagramFollowers,
            @RequestParam(value = "tiktokHandle", required = false) String tiktokHandle,
            @RequestParam(value = "tiktokFollowers", required = false) Integer tiktokFollowers,
            @RequestParam(value = "youtubeChannel", required = false) String youtubeChannel,
            @RequestParam(value = "youtubeSubscribers", required = false) Integer youtubeSubscribers,
            @RequestParam(value = "twitterHandle", required = false) String twitterHandle,
            @RequestParam(value = "twitterFollowers", required = false) Integer twitterFollowers,
            @RequestParam(value = "ratePerPost", required = false) String ratePerPost,
            @RequestParam(value = "contentTags", required = false) String contentTags,
            @RequestParam(value = "profilePhoto", required = false) MultipartFile profilePhoto,
            @RequestParam(value = "portfolioImages", required = false) List<MultipartFile> portfolioImages,
            HttpSession session) {
        
        Long userId = (Long) session.getAttribute("userId");
        String userRole = (String) session.getAttribute("userRole");
        
        if (userId == null || !"CREATOR".equals(userRole)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        
        try {
            // Create creator DTO from form data
            CreatorDTO creatorDTO = new CreatorDTO();
            creatorDTO.setNickname(nickname);
            creatorDTO.setCategory(category);
            creatorDTO.setWebsite(website);
            creatorDTO.setBio(bio);
            creatorDTO.setInstagramHandle(instagramHandle);
            creatorDTO.setInstagramFollowers(instagramFollowers);
            creatorDTO.setTiktokHandle(tiktokHandle);
            creatorDTO.setTiktokFollowers(tiktokFollowers);
            creatorDTO.setYoutubeChannel(youtubeChannel);
            creatorDTO.setYoutubeSubscribers(youtubeSubscribers);
            creatorDTO.setTwitterHandle(twitterHandle);
            creatorDTO.setTwitterFollowers(twitterFollowers);
            creatorDTO.setRatePerPost(ratePerPost);
            creatorDTO.setContentTags(contentTags);
            
            // Handle profile photo upload
            if (profilePhoto != null && !profilePhoto.isEmpty()) {
                String photoPath = saveImage(profilePhoto);
                creatorDTO.setProfilePhotoUrl(photoPath);
            }
            
            // Handle portfolio images upload
            if (portfolioImages != null && !portfolioImages.isEmpty()) {
                List<String> imagePaths = new ArrayList<>();
                for (MultipartFile image : portfolioImages) {
                    if (!image.isEmpty()) {
                        String imagePath = saveImage(image);
                        imagePaths.add(imagePath);
                    }
                }
                creatorDTO.setPortfolioImages(String.join(",", imagePaths));
            }
            
            CreatorDTO createdCreator = creatorService.createCreatorProfile(userId, creatorDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdCreator);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
    
    @PutMapping
    public ResponseEntity<CreatorDTO> updateCreatorProfile(@Valid @RequestBody CreatorDTO creatorDTO, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        String userRole = (String) session.getAttribute("userRole");
        
        if (userId == null || !"CREATOR".equals(userRole)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        
        try {
            CreatorDTO updatedCreator = creatorService.updateCreatorProfile(userId, creatorDTO);
            return ResponseEntity.ok(updatedCreator);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
    
    @GetMapping("/profile")
    public ResponseEntity<CreatorDTO> getCreatorProfile(HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        String userRole = (String) session.getAttribute("userRole");
        
        if (userId == null || !"CREATOR".equals(userRole)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        
        try {
            CreatorDTO creatorDTO = creatorService.getCreatorProfile(userId);
            return ResponseEntity.ok(creatorDTO);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    
    @GetMapping("/{userId}")
    public ResponseEntity<CreatorDTO> getCreatorProfileById(@PathVariable Long userId) {
        try {
            CreatorDTO creatorDTO = creatorService.getCreatorProfile(userId);
            return ResponseEntity.ok(creatorDTO);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    
    @GetMapping
    public ResponseEntity<List<CreatorDTO>> getAllCreators() {
        List<CreatorDTO> creators = creatorService.getAllCreators();
        return ResponseEntity.ok(creators);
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