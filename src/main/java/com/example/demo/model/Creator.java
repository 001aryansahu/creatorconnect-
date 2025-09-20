package com.example.demo.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "creators")
public class Creator {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @Column(name = "nickname", nullable = false)
    private String nickname;
    
    @Column(nullable = false)
    private String category;
    
    @Column
    private String website;
    
    @Column(columnDefinition = "TEXT")
    private String bio;
    
    @Column(name = "instagram_handle")
    private String instagramHandle;
    
    @Column(name = "instagram_followers")
    private Integer instagramFollowers;
    
    @Column(name = "tiktok_handle")
    private String tiktokHandle;
    
    @Column(name = "tiktok_followers")
    private Integer tiktokFollowers;
    
    @Column(name = "youtube_channel")
    private String youtubeChannel;
    
    @Column(name = "youtube_subscribers")
    private Integer youtubeSubscribers;
    
    @Column(name = "twitter_handle")
    private String twitterHandle;
    
    @Column(name = "twitter_followers")
    private Integer twitterFollowers;
    
    @Column(name = "rate_per_post")
    private String ratePerPost;
    
    @Column(name = "content_tags")
    private String contentTags;
    
    @Column(name = "profile_photo_url")
    private String profilePhotoUrl;
    
    @Column(name = "portfolio_images", columnDefinition = "TEXT")
    private String portfolioImages;
    
    @Column(name = "created_at")
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdAt;
    
    @Column(name = "updated_at")
    @Temporal(TemporalType.TIMESTAMP)
    private Date updatedAt;
    
    // Default constructor
    public Creator() {
    }
    
    // Constructor with fields
    public Creator(User user, String nickname, String category) {
        this.user = user;
        this.nickname = nickname;
        this.category = category;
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
    
    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = new Date();
    }
} 