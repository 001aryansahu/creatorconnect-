package com.example.demo.dto;

import com.example.demo.model.Creator;
import java.util.Date;

public class CreatorDTO {
    private Long id;
    private Long userId;
    private String nickname;
    private String category;
    private String website;
    private String bio;
    private String instagramHandle;
    private Integer instagramFollowers;
    private String tiktokHandle;
    private Integer tiktokFollowers;
    private String youtubeChannel;
    private Integer youtubeSubscribers;
    private String twitterHandle;
    private Integer twitterFollowers;
    private String ratePerPost;
    private String contentTags;
    private String profilePhotoUrl;
    private String portfolioImages;
    private Date createdAt;
    private Date updatedAt;
    
    // Default constructor
    public CreatorDTO() {
    }
    
    // Constructor from Creator entity
    public CreatorDTO(Creator creator) {
        this.id = creator.getId();
        this.userId = creator.getUser().getId();
        this.nickname = creator.getNickname();
        this.category = creator.getCategory();
        this.website = creator.getWebsite();
        this.bio = creator.getBio();
        this.instagramHandle = creator.getInstagramHandle();
        this.instagramFollowers = creator.getInstagramFollowers();
        this.tiktokHandle = creator.getTiktokHandle();
        this.tiktokFollowers = creator.getTiktokFollowers();
        this.youtubeChannel = creator.getYoutubeChannel();
        this.youtubeSubscribers = creator.getYoutubeSubscribers();
        this.twitterHandle = creator.getTwitterHandle();
        this.twitterFollowers = creator.getTwitterFollowers();
        this.ratePerPost = creator.getRatePerPost();
        this.contentTags = creator.getContentTags();
        this.profilePhotoUrl = creator.getProfilePhotoUrl();
        this.portfolioImages = creator.getPortfolioImages();
        this.createdAt = creator.getCreatedAt();
        this.updatedAt = creator.getUpdatedAt();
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
    
    public String getNickname() {
        return nickname;
    }
    
    public void setNickname(String nickname) {
        this.nickname = nickname;
    }
    
    public String getCategory() {
        return category;
    }
    
    public void setCategory(String category) {
        this.category = category;
    }
    
    public String getWebsite() {
        return website;
    }
    
    public void setWebsite(String website) {
        this.website = website;
    }
    
    public String getBio() {
        return bio;
    }
    
    public void setBio(String bio) {
        this.bio = bio;
    }
    
    public String getInstagramHandle() {
        return instagramHandle;
    }
    
    public void setInstagramHandle(String instagramHandle) {
        this.instagramHandle = instagramHandle;
    }
    
    public Integer getInstagramFollowers() {
        return instagramFollowers;
    }
    
    public void setInstagramFollowers(Integer instagramFollowers) {
        this.instagramFollowers = instagramFollowers;
    }
    
    public String getTiktokHandle() {
        return tiktokHandle;
    }
    
    public void setTiktokHandle(String tiktokHandle) {
        this.tiktokHandle = tiktokHandle;
    }
    
    public Integer getTiktokFollowers() {
        return tiktokFollowers;
    }
    
    public void setTiktokFollowers(Integer tiktokFollowers) {
        this.tiktokFollowers = tiktokFollowers;
    }
    
    public String getYoutubeChannel() {
        return youtubeChannel;
    }
    
    public void setYoutubeChannel(String youtubeChannel) {
        this.youtubeChannel = youtubeChannel;
    }
    
    public Integer getYoutubeSubscribers() {
        return youtubeSubscribers;
    }
    
    public void setYoutubeSubscribers(Integer youtubeSubscribers) {
        this.youtubeSubscribers = youtubeSubscribers;
    }
    
    public String getTwitterHandle() {
        return twitterHandle;
    }
    
    public void setTwitterHandle(String twitterHandle) {
        this.twitterHandle = twitterHandle;
    }
    
    public Integer getTwitterFollowers() {
        return twitterFollowers;
    }
    
    public void setTwitterFollowers(Integer twitterFollowers) {
        this.twitterFollowers = twitterFollowers;
    }
    
    public String getRatePerPost() {
        return ratePerPost;
    }
    
    public void setRatePerPost(String ratePerPost) {
        this.ratePerPost = ratePerPost;
    }
    
    public String getContentTags() {
        return contentTags;
    }
    
    public void setContentTags(String contentTags) {
        this.contentTags = contentTags;
    }
    
    public String getProfilePhotoUrl() {
        return profilePhotoUrl;
    }
    
    public void setProfilePhotoUrl(String profilePhotoUrl) {
        this.profilePhotoUrl = profilePhotoUrl;
    }
    
    public String getPortfolioImages() {
        return portfolioImages;
    }
    
    public void setPortfolioImages(String portfolioImages) {
        this.portfolioImages = portfolioImages;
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