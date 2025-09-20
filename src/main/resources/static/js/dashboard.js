// Hide preloader when page is loaded
window.addEventListener('load', function() {
    const preloader = document.querySelector('.preloader');
    if (preloader) {
        preloader.style.opacity = '0';
        setTimeout(() => {
            preloader.style.display = 'none';
        }, 500);
    }
});

// Set up the dashboard
document.addEventListener('DOMContentLoaded', function() {
    // Profile dropdown functionality
    const profileLogo = document.getElementById('profileLogo');
    const profileDropdown = document.getElementById('profileDropdown');
    
    if (profileLogo && profileDropdown) {
        profileLogo.addEventListener('click', function() {
            profileDropdown.classList.toggle('active');
        });
        
        // Close dropdown when clicking outside
        document.addEventListener('click', function(event) {
            if (!profileLogo.contains(event.target) && !profileDropdown.contains(event.target)) {
                profileDropdown.classList.remove('active');
            }
        });
    }
    
    // Set up search and filter functionality
    const creatorSearch = document.getElementById('creatorSearch');
    const categoryFilter = document.getElementById('categoryFilter');
    
    if (creatorSearch) {
        creatorSearch.addEventListener('input', filterCreators);
    }
    
    if (categoryFilter) {
        categoryFilter.addEventListener('change', filterCreators);
    }
    
    // Set up campaign button
    const newCampaignBtn = document.getElementById('newCampaignBtn');
    if (newCampaignBtn) {
        newCampaignBtn.addEventListener('click', function(e) {
            window.location.href = '/campaign-form';
        });
    }
    
    // Load user data
    loadUserData();
    
    // Load creators or campaigns based on user role
    const userRole = document.body.getAttribute('data-role');
    if (userRole === 'BRAND') {
        loadCreators();
    } else if (userRole === 'CREATOR') {
        loadCampaigns();
    }
    
    // Set up search and filter functionality
    setupSearchAndFilter();
});

// Load user data from session
function loadUserData() {
    fetch('/api/users/current')
        .then(response => {
            if (!response.ok) {
                throw new Error('Not authenticated');
            }
            return response.json();
        })
        .then(userData => {
            // Update profile information
            const userName = document.getElementById('userName');
            const userRole = document.getElementById('userRole');
            const profileImage = document.getElementById('profileImage');
            
            if (userName) userName.textContent = userData.name || userData.email;
            if (userRole) userRole.textContent = userData.role;
            
            // Update profile links
            const viewProfileLink = document.getElementById('viewProfileLink');
            const editProfileLink = document.getElementById('editProfileLink');
            
            if (userData.role === 'BRAND') {
                if (viewProfileLink) viewProfileLink.href = '/brand-profile';
                if (editProfileLink) editProfileLink.href = '/brand-profile/edit';
            } else if (userData.role === 'CREATOR') {
                if (viewProfileLink) viewProfileLink.href = '/creator-profile';
                if (editProfileLink) editProfileLink.href = '/creator-profile/edit';
            }
        })
        .catch(error => {
            console.error('Error loading user data:', error);
            // Redirect to login if not authenticated
            window.location.href = '/';
        });
}

// Load creators for brands
function loadCreators() {
    fetch('/api/creators')
        .then(response => response.json())
        .then(creators => {
            const creatorsGrid = document.getElementById('creatorsGrid');
            if (!creatorsGrid) return;
            
            // Clear any placeholder content
            const placeholders = creatorsGrid.querySelectorAll('.placeholder');
            placeholders.forEach(placeholder => placeholder.remove());
            
            // Add creators to the grid
            creators.forEach(creator => {
                const creatorCard = createCreatorCard(creator);
                creatorsGrid.appendChild(creatorCard);
            });
        })
        .catch(error => {
            console.error('Error loading creators:', error);
        });
}

// Create a creator card element
function createCreatorCard(creator) {
    const card = document.createElement('div');
    card.className = 'creator-card';
    card.setAttribute('data-category', creator.categories || '');
    
    // Format social media followers
    const formatFollowers = (count) => {
        if (!count) return '0';
        if (count >= 1000000) {
            return (count / 1000000).toFixed(1) + 'M';
        } else if (count >= 1000) {
            return (count / 1000).toFixed(1) + 'K';
        }
        return count.toString();
    };
    
    // Create card HTML
    card.innerHTML = `
        <div class="creator-header">
            <div class="creator-avatar">
                <img src="${creator.profileImage || `https://ui-avatars.com/api/?name=${encodeURIComponent(creator.name)}&background=random`}" alt="${creator.name}">
            </div>
            <div class="creator-info">
                <h3>${creator.name}</h3>
                <span class="creator-handle">@${creator.handle || creator.name.toLowerCase().replace(/\s+/g, '')}</span>
                ${creator.location ? `
                <div class="creator-location">
                    <i class="fas fa-map-marker-alt"></i>
                    <span>${creator.location}</span>
                </div>` : ''}
            </div>
        </div>
        <div class="creator-stats">
            <div class="stat">
                <span class="stat-value">${formatFollowers(creator.followers)}</span>
                <span class="stat-label">Followers</span>
            </div>
            <div class="stat">
                <span class="stat-value">${creator.rating || '0.0'}</span>
                <span class="stat-label">Rating</span>
            </div>
            <div class="stat">
                <span class="stat-value">${creator.campaignCount || '0'}</span>
                <span class="stat-label">Campaigns</span>
            </div>
        </div>
        <div class="creator-categories">
            ${(creator.categoryList || []).map(category => `<span class="category-tag">${category}</span>`).join('')}
        </div>
        <p class="creator-bio">${creator.bio || 'No bio available'}</p>
        <div class="creator-social">
            ${creator.instagramFollowers ? `
            <a href="#" class="social-icon instagram">
                <i class="fab fa-instagram"></i>
                <span>${formatFollowers(creator.instagramFollowers)}</span>
            </a>` : ''}
            ${creator.youtubeFollowers ? `
            <a href="#" class="social-icon youtube">
                <i class="fab fa-youtube"></i>
                <span>${formatFollowers(creator.youtubeFollowers)}</span>
            </a>` : ''}
            ${creator.tiktokFollowers ? `
            <a href="#" class="social-icon tiktok">
                <i class="fab fa-tiktok"></i>
                <span>${formatFollowers(creator.tiktokFollowers)}</span>
            </a>` : ''}
        </div>
        <a href="/creator/${creator.id}" class="view-profile-btn">View Full Profile</a>
    `;
    
    return card;
}

// Load campaigns for creators
function loadCampaigns() {
    fetch('/api/campaigns/active')
        .then(response => response.json())
        .then(campaigns => {
            const campaignsContainer = document.querySelector('.campaigns-container');
            if (!campaignsContainer) return;
            
            // Clear any placeholder content
            campaignsContainer.innerHTML = '';
            
            if (campaigns.length === 0) {
                campaignsContainer.innerHTML = '<div class="no-campaigns">No active campaigns available at the moment.</div>';
                return;
            }
            
            // Create campaigns grid
            const campaignsGrid = document.createElement('div');
            campaignsGrid.className = 'campaigns-grid';
            
            // Add campaigns to the grid
            campaigns.forEach(campaign => {
                const campaignCard = createCampaignCard(campaign);
                campaignsGrid.appendChild(campaignCard);
            });
            
            campaignsContainer.appendChild(campaignsGrid);
        })
        .catch(error => {
            console.error('Error loading campaigns:', error);
        });
}

// Create a campaign card element
function createCampaignCard(campaign) {
    const card = document.createElement('div');
    card.className = 'campaign-card';
    
    // Create card HTML
    card.innerHTML = `
        <div class="campaign-header">
            <div class="campaign-brand">
                <img src="${campaign.brandLogo || 'https://ui-avatars.com/api/?name=' + encodeURIComponent(campaign.brandName) + '&background=random'}" alt="${campaign.brandName}">
                <span>${campaign.brandName}</span>
            </div>
            <h3 class="campaign-title">${campaign.campaignName}</h3>
        </div>
        <div class="campaign-image">
            <img src="${campaign.imageUrl || '/img/default-campaign.jpg'}" alt="${campaign.campaignName}">
        </div>
        <div class="campaign-details">
            <p class="campaign-description">${campaign.campaignDescription}</p>
            <div class="campaign-meta">
                <div class="meta-item">
                    <i class="fas fa-money-bill-wave"></i>
                    <span>${campaign.campaignBudget}</span>
                </div>
                <div class="meta-item">
                    <i class="fas fa-calendar-alt"></i>
                    <span>Deadline: ${campaign.campaignDeadline}</span>
                </div>
            </div>
            <div class="campaign-tags">
                ${campaign.tags ? campaign.tags.split(',').map(tag => `<span class="tag">${tag.trim()}</span>`).join('') : ''}
            </div>
        </div>
        <div class="campaign-actions">
            <a href="/campaign/${campaign.id}" class="btn-view">View Details</a>
            <button class="btn-apply" data-campaign-id="${campaign.id}">Apply Now</button>
        </div>
    `;
    
    // Add event listener for apply button
    const applyButton = card.querySelector('.btn-apply');
    if (applyButton) {
        applyButton.addEventListener('click', function() {
            const campaignId = this.getAttribute('data-campaign-id');
            applyCampaign(campaignId);
        });
    }
    
    return card;
}

// Apply for a campaign
function applyCampaign(campaignId) {
    fetch(`/api/campaigns/${campaignId}/apply`, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        }
    })
    .then(response => {
        if (!response.ok) {
            throw new Error('Failed to apply');
        }
        return response.json();
    })
    .then(data => {
        alert('Successfully applied to campaign!');
    })
    .catch(error => {
        console.error('Error applying to campaign:', error);
        alert('Failed to apply to campaign. Please try again.');
    });
}

// Set up search and filter functionality
function setupSearchAndFilter() {
    const creatorSearch = document.getElementById('creatorSearch');
    const categoryFilter = document.getElementById('categoryFilter');
    
    if (creatorSearch) {
        creatorSearch.addEventListener('input', filterCreators);
    }
    
    if (categoryFilter) {
        categoryFilter.addEventListener('change', filterCreators);
    }
}

// Filter creators based on search and category
function filterCreators() {
    const searchTerm = document.getElementById('creatorSearch').value.toLowerCase();
    const categoryFilter = document.getElementById('categoryFilter').value.toLowerCase();
    const creatorCards = document.querySelectorAll('.creator-card');
    
    creatorCards.forEach(card => {
        const creatorName = card.querySelector('h3').textContent.toLowerCase();
        const creatorHandle = card.querySelector('.creator-handle').textContent.toLowerCase();
        const creatorBio = card.querySelector('.creator-bio').textContent.toLowerCase();
        const creatorCategories = card.getAttribute('data-category').toLowerCase();
        
        const matchesSearch = creatorName.includes(searchTerm) || 
                             creatorHandle.includes(searchTerm) || 
                             creatorBio.includes(searchTerm);
        
        const matchesCategory = categoryFilter === '' || creatorCategories.includes(categoryFilter);
        
        if (matchesSearch && matchesCategory) {
            card.style.display = 'flex';
        } else {
            card.style.display = 'none';
        }
    });
}

// Mobile menu toggle
document.addEventListener('DOMContentLoaded', function() {
    const mobileToggle = document.querySelector('.mobile-toggle');
    const navLinks = document.querySelector('.nav-links');
    
    if (mobileToggle && navLinks) {
        mobileToggle.addEventListener('click', function() {
            navLinks.classList.toggle('active');
            mobileToggle.classList.toggle('active');
        });
    }
});

// Add role switcher for testing (remove in production)
addRoleSwitcher();

// Update UI based on user role
updateUIForRole(userRole);
    
    // Add animation to dashboard cards
    const dashboardCards = document.querySelectorAll('.dashboard-card');
    
    // Create Intersection Observer
    const observer = new IntersectionObserver((entries) => {
        entries.forEach(entry => {
            if (entry.isIntersecting) {
                entry.target.style.opacity = '1';
                entry.target.style.transform = 'translateY(0)';
            }
        });
    }, { threshold: 0.1 });
    
    // Observe each card
    dashboardCards.forEach(card => {
        card.style.opacity = '0';
        card.style.transform = 'translateY(20px)';
        card.style.transition = 'opacity 0.5s ease, transform 0.5s ease';
        observer.observe(card);
    });
    
    // Direct approach: Add onclick handler to the button
    const newCampaignBtn = document.getElementById('newCampaignBtn');
    if (newCampaignBtn) {
        // Remove any existing event listeners
        newCampaignBtn.onclick = null;
        
        // Add direct onclick handler
        newCampaignBtn.onclick = function() {
            window.location.href = 'campaign-form.html';
            return false; // Prevent default action
        };
        
        console.log('Direct onclick handler added to New Campaign button');
    } else {
        console.log('New Campaign button not found');
    }
    
    // Campaign card click handler
    const campaignsCard = document.querySelector('.campaigns-card');
    if (campaignsCard) {
        campaignsCard.addEventListener('click', () => {
            if (userRole === 'brand') {
                showNotification('Manage your campaigns', 'info');
            } else {
                showNotification('Browse available campaigns', 'info');
            }
        });
    }
    
    // Function to update UI based on user role
    function updateUIForRole(role) {
        // Set body attribute for CSS styling
        document.body.setAttribute('data-role', role);
        
        // Show appropriate content
            if (role === 'brand') {
            if (brandContent) brandContent.style.display = 'block';
            if (creatorContent) creatorContent.style.display = 'none';
            if (newCampaignBtn) newCampaignBtn.style.display = 'flex';
            
            // Update welcome message
            if (welcomeMessage) {
                const brandName = profile.companyName || currentUser.name;
                welcomeMessage.textContent = `Welcome back, ${brandName}!`;
            }
            
            // Load brand-specific dashboard content
            if (brandContent) {
                loadCampaigns(document.getElementById('brandCampaigns'));
                loadRecommendedCreators();
            }
        } else if (role === 'creator') {
            if (brandContent) brandContent.style.display = 'none';
            if (creatorContent) creatorContent.style.display = 'block';
            if (newCampaignBtn) newCampaignBtn.style.display = 'none';
            
            // Update welcome message
            if (welcomeMessage) {
                const creatorName = profile.creatorNickname || currentUser.name;
                welcomeMessage.textContent = `Welcome back, ${creatorName}!`;
            }
            
            // Load creator-specific dashboard content
            if (creatorContent) {
                loadCampaignsForCreatorDashboard(document.getElementById('creatorCampaigns'));
            }
        }
        
        // Set profile edit link
        if (editProfileLink) {
            editProfileLink.href = role === 'brand' ? 'brand-profile.html' : 'creator-profile.html';
        }
        
        // Set profile image if available
        if (profileImage) {
            if (role === 'brand' && profile.logo) {
                profileImage.src = profile.logo;
                profileImage.alt = profile.companyName;
            } else if (role === 'creator' && profile.profilePhoto) {
                profileImage.src = profile.profilePhoto;
                profileImage.alt = profile.creatorNickname;
            } else {
                // Default profile image
                profileImage.src = 'img/default-profile.png';
                profileImage.alt = 'Profile';
            }
        }
    }
    
    // Add role switcher for testing (remove in production)
    function addRoleSwitcher() {
        const switcher = document.createElement('div');
        switcher.className = 'role-switcher';
        switcher.innerHTML = `
            <div class="role-switcher-toggle">
                <i class="fas fa-exchange-alt"></i>
            </div>
            <div class="role-switcher-options">
                <button class="role-option ${userRole === 'brand' ? 'active' : ''}" data-role="brand">Brand View</button>
                <button class="role-option ${userRole === 'creator' ? 'active' : ''}" data-role="creator">Creator View</button>
            </div>
        `;
        
        // Style the switcher
        const style = document.createElement('style');
        style.textContent = `
            .role-switcher {
                position: fixed;
                bottom: 20px;
                right: 20px;
                z-index: 1000;
            }
            .role-switcher-toggle {
                width: 40px;
                height: 40px;
                border-radius: 50%;
                background: linear-gradient(45deg, var(--primary-color), var(--secondary-color));
                display: flex;
                align-items: center;
                justify-content: center;
                cursor: pointer;
                box-shadow: 0 2px 10px rgba(0, 0, 0, 0.2);
                color: var(--dark-color);
            }
            .role-switcher-options {
                position: absolute;
                bottom: 50px;
                right: 0;
                background-color: rgba(26, 26, 46, 0.95);
                border-radius: 10px;
                padding: 10px;
                display: none;
                flex-direction: column;
                gap: 5px;
                box-shadow: 0 2px 10px rgba(0, 0, 0, 0.2);
                border: 1px solid rgba(0, 238, 255, 0.2);
            }
            .role-switcher:hover .role-switcher-options {
                display: flex;
            }
            .role-option {
                padding: 8px 15px;
                border: none;
                background: none;
                color: var(--light-color);
                cursor: pointer;
                border-radius: 5px;
                text-align: left;
                transition: all 0.3s ease;
            }
            .role-option:hover {
                background-color: rgba(0, 238, 255, 0.1);
            }
            .role-option.active {
                background-color: rgba(0, 238, 255, 0.2);
                color: var(--primary-color);
            }
        `;
        document.head.appendChild(style);
        
        // Add event listeners to role options
        switcher.querySelectorAll('.role-option').forEach(option => {
            option.addEventListener('click', () => {
                const newRole = option.getAttribute('data-role');
                document.body.setAttribute('data-role', newRole);
                updateUIForRole(newRole);
                
                // Update active state
                switcher.querySelectorAll('.role-option').forEach(opt => {
                    opt.classList.remove('active');
                });
                option.classList.add('active');
                
                showNotification(`Switched to ${newRole} view`, 'success');
            });
        });
        
        document.body.appendChild(switcher);
    }
    
    // Notification system
    function showNotification(message, type) {
        // Remove existing notification if any
        const existingNotification = document.querySelector('.notification');
        if (existingNotification) {
            existingNotification.remove();
        }

        // Create new notification
        const notification = document.createElement('div');
        notification.className = `notification ${type}`;
        notification.textContent = message;

        // Add icon based on type
        const icon = document.createElement('i');
        icon.className = type === 'success' ? 'fas fa-check-circle' : 
                        type === 'error' ? 'fas fa-exclamation-circle' : 
                        'fas fa-info-circle';
        notification.prepend(icon);

        // Add notification to the page
        document.body.appendChild(notification);

        // Add styles dynamically
        notification.style.position = 'fixed';
        notification.style.top = '90px'; // Below navbar
        notification.style.right = '20px';
        notification.style.padding = '15px 25px';
        notification.style.borderRadius = '10px';
        notification.style.color = 'white';
        notification.style.backgroundColor = 
            type === 'success' ? '#4CAF50' : 
            type === 'error' ? '#f44336' : 
            '#2196F3';
        notification.style.boxShadow = 
            type === 'success' ? '0 0 10px rgba(76, 175, 80, 0.7), 0 0 20px rgba(76, 175, 80, 0.5)' : 
            type === 'error' ? '0 0 10px rgba(244, 67, 54, 0.7), 0 0 20px rgba(244, 67, 54, 0.5)' :
            '0 0 10px rgba(33, 150, 243, 0.7), 0 0 20px rgba(33, 150, 243, 0.5)';
        notification.style.zIndex = '1000';
        notification.style.display = 'flex';
        notification.style.alignItems = 'center';
        notification.style.gap = '10px';
        notification.style.animation = 'slideIn 0.5s ease-out';

        // Remove notification after 3 seconds
        setTimeout(() => {
            notification.style.animation = 'slideOut 0.5s ease-out';
            setTimeout(() => notification.remove(), 500);
        }, 3000);
    }

    // Add notification animations
    const style = document.createElement('style');
    style.textContent = `
        @keyframes slideIn {
            from { transform: translateX(100%); opacity: 0; }
            to { transform: translateX(0); opacity: 1; }
        }
        @keyframes slideOut {
            from { transform: translateX(0); opacity: 1; }
            to { transform: translateX(100%); opacity: 0; }
        }
    `;
    document.head.appendChild(style);

    // Search and Filter Functionality
    const creatorSearch = document.getElementById('creatorSearch');
    const categoryFilter = document.getElementById('categoryFilter');
    const creatorCards = document.querySelectorAll('.creator-card');

    // Search function
    function filterCreators() {
        const searchTerm = creatorSearch.value.toLowerCase();
        const selectedCategory = categoryFilter.value.toLowerCase();

        creatorCards.forEach(card => {
            const creatorName = card.querySelector('h3').textContent.toLowerCase();
            const creatorBio = card.querySelector('.creator-bio').textContent.toLowerCase();
            const creatorHandle = card.querySelector('.creator-handle').textContent.toLowerCase();
            const creatorCategories = card.getAttribute('data-category').toLowerCase();

            const matchesSearch = creatorName.includes(searchTerm) || 
                                creatorBio.includes(searchTerm) || 
                                creatorHandle.includes(searchTerm);

            const matchesCategory = selectedCategory === '' || creatorCategories.includes(selectedCategory);

            if (matchesSearch && matchesCategory) {
                card.style.display = 'block';
                // Add fade-in animation
                card.style.opacity = '0';
                setTimeout(() => {
                    card.style.opacity = '1';
                }, 50);
            } else {
                card.style.display = 'none';
            }
        });
    }

    // Event listeners for search and filter
    creatorSearch.addEventListener('input', filterCreators);
    categoryFilter.addEventListener('change', filterCreators);

    // Initialize tooltips or any other UI enhancements
    document.addEventListener('DOMContentLoaded', () => {
        // Add any additional initialization code here
    });

// Function to animate dashboard elements
function animateDashboardElements() {
    // Animate dashboard sections
    const sections = document.querySelectorAll('.dashboard-section');
    sections.forEach((section, index) => {
        section.style.opacity = '0';
        section.style.transform = 'translateY(20px)';
        setTimeout(() => {
            section.style.transition = 'opacity 0.5s ease, transform 0.5s ease';
            section.style.opacity = '1';
            section.style.transform = 'translateY(0)';
        }, 100 * (index + 1));
    });
    
    // Animate stat cards
    const statCards = document.querySelectorAll('.stat-card');
    statCards.forEach((card, index) => {
        card.style.opacity = '0';
        card.style.transform = 'translateY(20px)';
        setTimeout(() => {
            card.style.transition = 'opacity 0.5s ease, transform 0.5s ease';
            card.style.opacity = '1';
            card.style.transform = 'translateY(0)';
        }, 100 * (index + 1));
    });
    
    // Animate campaign cards
    const campaignCards = document.querySelectorAll('.campaign-card');
    campaignCards.forEach((card, index) => {
        card.style.opacity = '0';
        card.style.transform = 'translateY(20px)';
        setTimeout(() => {
            card.style.transition = 'opacity 0.5s ease, transform 0.5s ease';
            card.style.opacity = '1';
            card.style.transform = 'translateY(0)';
        }, 100 * (index + 1));
    });
    
    // Animate creator cards
    const creatorCards = document.querySelectorAll('.creator-card');
    creatorCards.forEach((card, index) => {
        card.style.opacity = '0';
        card.style.transform = 'translateY(20px)';
        setTimeout(() => {
            card.style.transition = 'opacity 0.5s ease, transform 0.5s ease';
            card.style.opacity = '1';
            card.style.transform = 'translateY(0)';
        }, 100 * (index + 1));
    });
}

// Function to load recommended creators for brands
function loadRecommendedCreators() {
    const creatorsGrid = document.querySelector('.creators-grid');
    if (!creatorsGrid) return;
    
    // Clear any existing content
    creatorsGrid.innerHTML = '';
    
    // Sample creator data - in a real app, this would come from an API
    const creators = [
        {
            name: 'Jane Doe',
            category: 'Fashion, Lifestyle',
            avatar: 'https://ui-avatars.com/api/?name=Jane+Doe&background=random',
            instagram: '120K',
            tiktok: '250K'
        },
        {
            name: 'John Smith',
            category: 'Technology, Gaming',
            avatar: 'https://ui-avatars.com/api/?name=John+Smith&background=random',
            youtube: '500K',
            twitter: '80K'
        },
        {
            name: 'Alex Johnson',
            category: 'Fitness, Health',
            avatar: 'https://ui-avatars.com/api/?name=Alex+Johnson&background=random',
            instagram: '85K',
            youtube: '120K'
        },
        {
            name: 'Sarah Williams',
            category: 'Beauty, Makeup',
            avatar: 'https://ui-avatars.com/api/?name=Sarah+Williams&background=random',
            tiktok: '300K',
            instagram: '150K'
        }
    ];
    
    // Create creator cards
    creators.forEach(creator => {
        const creatorCard = document.createElement('div');
        creatorCard.className = 'creator-card';
        
        let statsHTML = '';
        if (creator.instagram) {
            statsHTML += `
                <div class="stat">
                    <i class="fab fa-instagram"></i>
                    <span>${creator.instagram}</span>
                </div>
            `;
        }
        if (creator.tiktok) {
            statsHTML += `
                <div class="stat">
                    <i class="fab fa-tiktok"></i>
                    <span>${creator.tiktok}</span>
                </div>
            `;
        }
        if (creator.youtube) {
            statsHTML += `
                <div class="stat">
                    <i class="fab fa-youtube"></i>
                    <span>${creator.youtube}</span>
                </div>
            `;
        }
        if (creator.twitter) {
            statsHTML += `
                <div class="stat">
                    <i class="fab fa-twitter"></i>
                    <span>${creator.twitter}</span>
                </div>
            `;
        }
        
        creatorCard.innerHTML = `
            <div class="creator-header">
                <img src="${creator.avatar}" alt="Creator">
                <div class="creator-info">
                    <h3>${creator.name}</h3>
                    <p>${creator.category}</p>
                </div>
            </div>
            <div class="creator-stats">
                ${statsHTML}
            </div>
            <a href="#" class="btn-secondary">View Profile</a>
        `;
        
        creatorsGrid.appendChild(creatorCard);
    });
}

// Function to load campaigns directly into the creator dashboard
function loadCampaignsForCreatorDashboard(container) {
    if (!container) return;
    
    // Add a featured campaign section
    const featuredSection = document.createElement('div');
    featuredSection.className = 'featured-campaign';
    featuredSection.innerHTML = `
        <div class="featured-campaign-content">
            <div class="featured-badge">
                <i class="fas fa-star"></i> Featured Campaign
            </div>
            <h3>Summer Fashion Collection 2023</h3>
            <p class="featured-description">Join our exclusive summer campaign and showcase our latest fashion collection to your audience. We're looking for fashion influencers with a strong presence on Instagram and TikTok.</p>
            <div class="featured-details">
                <div class="featured-detail">
                    <i class="fas fa-dollar-sign"></i>
                    <span>$3,000 - $5,000</span>
                </div>
                <div class="featured-detail">
                    <i class="fas fa-calendar-alt"></i>
                    <span>Ends Aug 15, 2023</span>
                </div>
                <div class="featured-detail">
                    <i class="fas fa-users"></i>
                    <span>10 creators needed</span>
                </div>
            </div>
            <div class="featured-tags">
                <span>Fashion</span>
                <span>Summer</span>
                <span>Exclusive</span>
            </div>
            <a href="campaign-details.html?id=featured" class="btn featured-btn">Apply Now</a>
        </div>
        <div class="featured-campaign-image">
            <img src="https://source.unsplash.com/random/600x400/?summer,fashion" alt="Summer Fashion Campaign">
        </div>
    `;
    
    // Add the featured section to the container
    container.appendChild(featuredSection);
    
    // Add campaign filter section
    const filterSection = document.createElement('div');
    filterSection.className = 'campaign-filters';
    filterSection.innerHTML = `
        <div class="filter-group">
            <label for="categoryFilter">Category:</label>
            <select id="categoryFilter">
                <option value="all">All Categories</option>
                <option value="fashion">Fashion</option>
                <option value="technology">Technology</option>
                <option value="fitness">Fitness</option>
                <option value="beauty">Beauty</option>
                <option value="travel">Travel</option>
                <option value="food">Food</option>
            </select>
        </div>
        <div class="filter-group">
            <label for="platformFilter">Platform:</label>
            <select id="platformFilter">
                <option value="all">All Platforms</option>
                <option value="instagram">Instagram</option>
                <option value="tiktok">TikTok</option>
                <option value="youtube">YouTube</option>
                <option value="twitter">Twitter</option>
            </select>
        </div>
        <div class="filter-group">
            <label for="budgetFilter">Budget:</label>
            <select id="budgetFilter">
                <option value="all">All Budgets</option>
                <option value="low">Under $1,000</option>
                <option value="medium">$1,000 - $3,000</option>
                <option value="high">$3,000+</option>
            </select>
        </div>
        <button class="filter-btn">
            <i class="fas fa-filter"></i> Filter
        </button>
    `;
    
    // Add the filter section to the container
    container.appendChild(filterSection);
    
    // Sample campaign data - in a real app, this would come from an API
    const campaigns = [
        {
            id: 1,
            title: 'Summer Collection Promotion',
            brand: 'Brand X',
            brandAvatar: 'https://ui-avatars.com/api/?name=Brand+X&background=random',
            budget: '$1,000 - $2,000',
            deadline: 'Aug 30, 2023',
            platforms: 'Instagram, TikTok',
            tags: ['Fashion', 'Summer', 'Lifestyle'],
            description: 'Promote our summer collection with creative content that showcases our products in real-life settings.',
            image: 'https://source.unsplash.com/random/300x200/?summer,fashion'
        },
        {
            id: 2,
            title: 'New Gadget Launch',
            brand: 'Tech Co',
            brandAvatar: 'https://ui-avatars.com/api/?name=Tech+Co&background=random',
            budget: '$2,000 - $5,000',
            deadline: 'Sep 15, 2023',
            platforms: 'YouTube, Twitter',
            tags: ['Technology', 'Gadgets', 'Review'],
            description: 'Create an in-depth review of our latest tech gadget, highlighting its innovative features and real-world applications.',
            image: 'https://source.unsplash.com/random/300x200/?technology,gadget'
        },
        {
            id: 3,
            title: 'Fitness Challenge',
            brand: 'FitLife',
            brandAvatar: 'https://ui-avatars.com/api/?name=FitLife&background=random',
            budget: '$1,500 - $3,000',
            deadline: 'Oct 5, 2023',
            platforms: 'Instagram, YouTube',
            tags: ['Fitness', 'Health', 'Challenge'],
            description: 'Host a 7-day fitness challenge using our products and motivate your audience to join you on this health journey.',
            image: 'https://source.unsplash.com/random/300x200/?fitness,workout'
        },
        {
            id: 4,
            title: 'Beauty Product Review',
            brand: 'Glow Beauty',
            brandAvatar: 'https://ui-avatars.com/api/?name=Glow+Beauty&background=random',
            budget: '$800 - $1,500',
            deadline: 'Sep 10, 2023',
            platforms: 'TikTok, Instagram',
            tags: ['Beauty', 'Skincare', 'Review'],
            description: 'Create before-and-after content showcasing the results of our new skincare line after 2 weeks of use.',
            image: 'https://source.unsplash.com/random/300x200/?beauty,skincare'
        },
        {
            id: 5,
            title: 'Travel Destination Highlight',
            brand: 'Wanderlust Travel',
            brandAvatar: 'https://ui-avatars.com/api/?name=Wanderlust+Travel&background=random',
            budget: '$2,500 - $4,000',
            deadline: 'Oct 20, 2023',
            platforms: 'Instagram, YouTube',
            tags: ['Travel', 'Adventure', 'Lifestyle'],
            description: 'Create engaging content about your experience at one of our partner resorts, highlighting activities and amenities.',
            image: 'https://source.unsplash.com/random/300x200/?travel,resort'
        },
        {
            id: 6,
            title: 'Food Recipe Collaboration',
            brand: 'Tasty Bites',
            brandAvatar: 'https://ui-avatars.com/api/?name=Tasty+Bites&background=random',
            budget: '$1,200 - $2,500',
            deadline: 'Sep 25, 2023',
            platforms: 'TikTok, Instagram',
            tags: ['Food', 'Cooking', 'Recipe'],
            description: 'Create a unique recipe using our products and share it with your audience in an engaging cooking video.',
            image: 'https://source.unsplash.com/random/300x200/?food,cooking'
        }
    ];
    
    // Add section title
    const sectionTitle = document.createElement('h3');
    sectionTitle.className = 'section-title';
    sectionTitle.innerHTML = 'Available Campaigns <span class="campaign-count">' + campaigns.length + ' campaigns</span>';
    container.appendChild(sectionTitle);
    
    // Create campaigns grid
    const campaignsGrid = document.createElement('div');
    campaignsGrid.className = 'campaigns-grid';
    container.appendChild(campaignsGrid);
    
    // Create campaign cards
    campaigns.forEach(campaign => {
        const campaignCard = document.createElement('div');
        campaignCard.className = 'campaign-card';
        
        let tagsHTML = '';
        campaign.tags.forEach(tag => {
            tagsHTML += `<span>${tag}</span>`;
        });
        
        campaignCard.innerHTML = `
            <div class="campaign-image">
                <img src="${campaign.image}" alt="${campaign.title}">
                <div class="campaign-brand">
                    <img src="${campaign.brandAvatar}" alt="${campaign.brand}">
                    <span>${campaign.brand}</span>
                </div>
            </div>
            <div class="campaign-content">
                <h3>${campaign.title}</h3>
                <p class="campaign-description">${campaign.description}</p>
                <div class="campaign-details">
                    <div class="detail">
                        <i class="fas fa-dollar-sign"></i>
                        <span>${campaign.budget}</span>
                    </div>
                    <div class="detail">
                        <i class="fas fa-calendar-alt"></i>
                        <span>${campaign.deadline}</span>
                    </div>
                    <div class="detail">
                        <i class="fas fa-hashtag"></i>
                        <span>${campaign.platforms}</span>
                    </div>
                </div>
                <div class="campaign-tags">
                    ${tagsHTML}
                </div>
                <div class="campaign-actions">
                    <a href="campaign-details.html?id=${campaign.id}" class="btn-secondary view-details-btn">View Details</a>
                    <a href="campaign-apply.html?id=${campaign.id}" class="btn apply-btn">Apply</a>
                </div>
            </div>
        `;
        
        // Add click event to the entire card to navigate to details page
        campaignCard.addEventListener('click', function(e) {
            // Prevent default only if the click is not on a button
            if (!e.target.closest('.campaign-actions a')) {
                e.preventDefault();
                window.location.href = `campaign-details.html?id=${campaign.id}`;
            }
        });
        
        campaignsGrid.appendChild(campaignCard);
    });
    
    // Add CSS for the campaign display
    const styleElement = document.createElement('style');
    styleElement.textContent = `
        .campaigns-container {
            width: 100%;
        }
        
        .featured-campaign {
            display: flex;
            background: linear-gradient(135deg, #4361ee, #4cc9f0);
            border-radius: 12px;
            overflow: hidden;
            margin-bottom: 30px;
            box-shadow: 0 10px 30px rgba(67, 97, 238, 0.15);
            cursor: pointer;
            transition: all 0.3s ease;
        }
        
        .featured-campaign:hover {
            transform: translateY(-5px);
            box-shadow: 0 15px 40px rgba(67, 97, 238, 0.25);
        }
        
        .featured-campaign-content {
            flex: 1;
            padding: 30px;
            color: white;
        }
        
        .featured-campaign-image {
            flex: 1;
            min-height: 300px;
            position: relative;
        }
        
        .featured-campaign-image img {
            width: 100%;
            height: 100%;
            object-fit: cover;
            position: absolute;
            top: 0;
            left: 0;
        }
        
        .featured-badge {
            display: inline-block;
            background-color: rgba(255, 255, 255, 0.2);
            padding: 8px 15px;
            border-radius: 50px;
            margin-bottom: 15px;
            font-weight: 600;
            font-size: 14px;
            color: white;
        }
        
        .featured-badge i {
            margin-right: 5px;
            color: #ffd166;
        }
        
        .featured-campaign h3 {
            font-size: 28px;
            margin-bottom: 15px;
            font-weight: 700;
            color: white;
        }
        
        .featured-description {
            margin-bottom: 20px;
            opacity: 0.9;
            font-size: 16px;
            line-height: 1.6;
            color: white;
        }
        
        .featured-details {
            display: flex;
            gap: 20px;
            margin-bottom: 20px;
        }
        
        .featured-detail {
            display: flex;
            align-items: center;
            background-color: rgba(255, 255, 255, 0.1);
            padding: 8px 15px;
            border-radius: 8px;
            color: white;
        }
        
        .featured-detail i {
            margin-right: 8px;
            color: white;
        }
        
        .featured-tags {
            display: flex;
            gap: 10px;
            margin-bottom: 25px;
        }
        
        .featured-tags span {
            background-color: rgba(255, 255, 255, 0.15);
            padding: 5px 15px;
            border-radius: 50px;
            font-size: 14px;
            color: white;
        }
        
        .featured-btn {
            background-color: white;
            color: #4361ee;
            padding: 12px 25px;
            border-radius: 50px;
            font-weight: 600;
            display: inline-block;
            text-decoration: none;
            transition: all 0.3s ease;
        }
        
        .featured-btn:hover {
            transform: translateY(-3px);
            box-shadow: 0 5px 15px rgba(255, 255, 255, 0.3);
        }
        
        .campaign-filters {
            display: flex;
            gap: 15px;
            margin-bottom: 25px;
            background-color: white;
            padding: 15px 20px;
            border-radius: 12px;
            box-shadow: 0 5px 15px rgba(0, 0, 0, 0.05);
            align-items: center;
            flex-wrap: wrap;
        }
        
        .filter-group {
            display: flex;
            align-items: center;
            gap: 10px;
        }
        
        .filter-group label {
            font-weight: 600;
            color: #2b2d42;
            font-size: 14px;
        }
        
        .filter-group select {
            padding: 8px 15px;
            border: 1px solid #e9ecef;
            border-radius: 8px;
            background-color: #f8f9fa;
            color: #2b2d42;
            font-size: 14px;
            min-width: 150px;
        }
        
        .filter-btn {
            margin-left: auto;
            background: linear-gradient(45deg, #4361ee, #4cc9f0);
            color: white;
            border: none;
            padding: 8px 20px;
            border-radius: 8px;
            cursor: pointer;
            font-weight: 600;
            display: flex;
            align-items: center;
            gap: 8px;
            transition: all 0.3s ease;
        }
        
        .filter-btn:hover {
            transform: translateY(-2px);
            box-shadow: 0 5px 15px rgba(67, 97, 238, 0.2);
        }
        
        .section-title {
            font-size: 20px;
            margin-bottom: 20px;
            color: #2b2d42;
            font-weight: 600;
            display: flex;
            align-items: center;
            justify-content: space-between;
        }
        
        .campaign-count {
            font-size: 14px;
            color: #6c757d;
            font-weight: 400;
        }
        
        .campaigns-grid {
            display: grid;
            grid-template-columns: repeat(auto-fill, minmax(350px, 1fr));
            gap: 25px;
        }
        
        .campaign-card {
            background-color: white;
            border-radius: 12px;
            overflow: hidden;
            box-shadow: 0 5px 15px rgba(0, 0, 0, 0.05);
            transition: all 0.3s ease;
            display: flex;
            flex-direction: column;
            border: none;
            cursor: pointer;
        }
        
        .campaign-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 15px 30px rgba(0, 0, 0, 0.1);
        }
        
        .campaign-image {
            height: 180px;
            position: relative;
            overflow: hidden;
        }
        
        .campaign-image img {
            width: 100%;
            height: 100%;
            object-fit: cover;
            transition: transform 0.5s ease;
        }
        
        .campaign-card:hover .campaign-image img {
            transform: scale(1.05);
        }
        
        .campaign-brand {
            position: absolute;
            bottom: 15px;
            left: 15px;
            display: flex;
            align-items: center;
            background-color: rgba(255, 255, 255, 0.9);
            padding: 5px 12px;
            border-radius: 50px;
            box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
        }
        
        .campaign-brand img {
            width: 24px;
            height: 24px;
            border-radius: 50%;
            margin-right: 8px;
        }
        
        .campaign-brand span {
            font-weight: 600;
            font-size: 14px;
            color: #2b2d42;
        }
        
        .campaign-content {
            padding: 20px;
            flex-grow: 1;
            display: flex;
            flex-direction: column;
        }
        
        .campaign-content h3 {
            font-size: 18px;
            margin-bottom: 10px;
            color: #2b2d42;
            font-weight: 600;
        }
        
        .campaign-description {
            color: #4f5d75;
            font-size: 14px;
            margin-bottom: 15px;
            line-height: 1.5;
        }
        
        .campaign-details {
            display: flex;
            flex-wrap: wrap;
            gap: 10px;
            margin-bottom: 15px;
        }
        
        .detail {
            display: flex;
            align-items: center;
            background-color: #f8f9fa;
            padding: 6px 12px;
            border-radius: 6px;
            font-size: 13px;
            color: #2b2d42;
        }
        
        .detail i {
            margin-right: 6px;
            color: #4361ee;
        }
        
        .detail span {
            color: #2b2d42;
        }
        
        .campaign-tags {
            display: flex;
            flex-wrap: wrap;
            gap: 8px;
            margin-bottom: 20px;
        }
        
        .campaign-tags span {
            background-color: rgba(67, 97, 238, 0.1);
            color: #4361ee;
            padding: 4px 12px;
            border-radius: 50px;
            font-size: 12px;
            font-weight: 500;
        }
        
        .campaign-actions {
            display: flex;
            gap: 10px;
            margin-top: auto;
        }
        
        .view-details-btn {
            flex: 1;
            text-align: center;
            padding: 8px 0;
            font-size: 14px;
            color: #4361ee;
            background-color: white;
            border: 1px solid #4361ee;
            border-radius: 8px;
            transition: all 0.3s ease;
        }
        
        .view-details-btn:hover {
            background-color: #f0f5ff;
        }
        
        .apply-btn {
            flex: 1;
            text-align: center;
            padding: 8px 0;
            font-size: 14px;
            color: white;
            background: linear-gradient(45deg, #4361ee, #4cc9f0);
            border: none;
            border-radius: 8px;
            transition: all 0.3s ease;
        }
        
        .apply-btn:hover {
            transform: translateY(-2px);
            box-shadow: 0 5px 15px rgba(67, 97, 238, 0.2);
        }
        
        @media (max-width: 992px) {
            .featured-campaign {
                flex-direction: column;
            }
            
            .featured-campaign-image {
                min-height: 200px;
            }
            
            .campaigns-grid {
                grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
            }
        }
        
        @media (max-width: 768px) {
            .campaigns-grid {
                grid-template-columns: 1fr;
            }
            
            .campaign-filters {
                flex-direction: column;
                align-items: stretch;
            }
            
            .filter-btn {
                margin-left: 0;
                margin-top: 10px;
            }
        }
    `;
    
    document.head.appendChild(styleElement);
    
    // Add event listeners for filters
    document.querySelector('.filter-btn').addEventListener('click', function() {
        const category = document.getElementById('categoryFilter').value;
        const platform = document.getElementById('platformFilter').value;
        const budget = document.getElementById('budgetFilter').value;
        
        // In a real application, you would filter the campaigns based on these values
        console.log('Filtering campaigns by:', { category, platform, budget });
        alert('Filtering campaigns by: ' + category + ', ' + platform + ', ' + budget);
    });
    
    // Add click event to the featured campaign
    featuredSection.addEventListener('click', function(e) {
        // Prevent default only if the click is not on the Apply Now button
        if (!e.target.closest('.featured-btn')) {
            e.preventDefault();
            window.location.href = 'campaign-details.html?id=featured';
        }
    });
} 