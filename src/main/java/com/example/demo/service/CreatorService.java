package com.example.demo.service;

import com.example.demo.dto.CreatorDTO;
import com.example.demo.model.Creator;
import com.example.demo.model.User;
import com.example.demo.repository.CreatorRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CreatorService {
    
    private final CreatorRepository creatorRepository;
    private final UserRepository userRepository;
    
    @Autowired
    public CreatorService(CreatorRepository creatorRepository, UserRepository userRepository) {
        this.creatorRepository = creatorRepository;
        this.userRepository = userRepository;
    }
    
    public CreatorDTO createCreatorProfile(Long userId, CreatorDTO creatorDTO) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        // Check if user is a creator
        if (user.getRole() != User.UserRole.CREATOR) {
            throw new RuntimeException("User is not a creator");
        }
        
        // Check if creator profile already exists
        if (creatorRepository.existsByUser(user)) {
            throw new RuntimeException("Creator profile already exists for this user");
        }
        
        // Create new creator profile
        Creator creator = new Creator();
        creator.setUser(user);
        creator.setNickname(creatorDTO.getNickname());
        creator.setCategory(creatorDTO.getCategory());
        creator.setWebsite(creatorDTO.getWebsite());
        creator.setBio(creatorDTO.getBio());
        creator.setInstagramHandle(creatorDTO.getInstagramHandle());
        creator.setInstagramFollowers(creatorDTO.getInstagramFollowers());
        creator.setTiktokHandle(creatorDTO.getTiktokHandle());
        creator.setTiktokFollowers(creatorDTO.getTiktokFollowers());
        creator.setYoutubeChannel(creatorDTO.getYoutubeChannel());
        creator.setYoutubeSubscribers(creatorDTO.getYoutubeSubscribers());
        creator.setTwitterHandle(creatorDTO.getTwitterHandle());
        creator.setTwitterFollowers(creatorDTO.getTwitterFollowers());
        creator.setRatePerPost(creatorDTO.getRatePerPost());
        creator.setContentTags(creatorDTO.getContentTags());
        creator.setProfilePhotoUrl(creatorDTO.getProfilePhotoUrl());
        creator.setPortfolioImages(creatorDTO.getPortfolioImages());
        creator.setCreatedAt(new Date());
        
        // Save creator profile
        Creator savedCreator = creatorRepository.save(creator);
        
        // Return DTO
        return new CreatorDTO(savedCreator);
    }
    
    public CreatorDTO updateCreatorProfile(Long userId, CreatorDTO creatorDTO) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        // Find existing creator profile
        Creator creator = creatorRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Creator profile not found"));
        
        // Update fields
        creator.setNickname(creatorDTO.getNickname());
        creator.setCategory(creatorDTO.getCategory());
        creator.setWebsite(creatorDTO.getWebsite());
        creator.setBio(creatorDTO.getBio());
        creator.setInstagramHandle(creatorDTO.getInstagramHandle());
        creator.setInstagramFollowers(creatorDTO.getInstagramFollowers());
        creator.setTiktokHandle(creatorDTO.getTiktokHandle());
        creator.setTiktokFollowers(creatorDTO.getTiktokFollowers());
        creator.setYoutubeChannel(creatorDTO.getYoutubeChannel());
        creator.setYoutubeSubscribers(creatorDTO.getYoutubeSubscribers());
        creator.setTwitterHandle(creatorDTO.getTwitterHandle());
        creator.setTwitterFollowers(creatorDTO.getTwitterFollowers());
        creator.setRatePerPost(creatorDTO.getRatePerPost());
        creator.setContentTags(creatorDTO.getContentTags());
        creator.setProfilePhotoUrl(creatorDTO.getProfilePhotoUrl());
        creator.setPortfolioImages(creatorDTO.getPortfolioImages());
        
        // Save updated creator profile
        Creator updatedCreator = creatorRepository.save(creator);
        
        // Return DTO
        return new CreatorDTO(updatedCreator);
    }
    
    public CreatorDTO getCreatorProfile(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        // Find creator profile
        Creator creator = creatorRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Creator profile not found"));
        
        // Return DTO
        return new CreatorDTO(creator);
    }
    
    public List<CreatorDTO> getAllCreators() {
        return creatorRepository.findAll().stream()
                .map(CreatorDTO::new)
                .collect(Collectors.toList());
    }
} 