"// Profile JavaScript file" 

// Wait for the DOM to be fully loaded
document.addEventListener('DOMContentLoaded', function() {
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

    // Check if user is logged in by making a request to the server
    fetch('/api/users/current')
        .then(response => {
            if (!response.ok) {
                throw new Error('No active session');
            }
            return response.json();
        })
        .then(userData => {
            console.log('User session loaded:', userData);
            initializeProfileForms(userData);
        })
        .catch(error => {
            console.error('Error loading user session:', error);
            // Redirect to login if no session exists
            window.location.href = '/';
        });

    function initializeProfileForms(currentUser) {
    // Handle Brand Profile Form
    const brandProfileForm = document.getElementById('brandProfileForm');
    if (brandProfileForm) {
            // Load existing profile data if available
            loadBrandProfileData(currentUser.id);
            
            // Pre-fill name if available from session
            if (currentUser && currentUser.role === 'BRAND') {
            const companyNameInput = document.getElementById('companyName');
            if (companyNameInput && !companyNameInput.value) {
                    companyNameInput.value = currentUser.name || '';
            }
        }
        
        brandProfileForm.addEventListener('submit', function(e) {
            e.preventDefault();
            
                // Create FormData object for file upload
                const formData = new FormData();
                
                // Add form fields to FormData
                formData.append('companyName', document.getElementById('companyName').value);
                formData.append('industry', document.getElementById('industry').value);
                formData.append('companyWebsite', document.getElementById('companyWebsite').value);
                formData.append('companyDescription', document.getElementById('companyDescription').value);
                formData.append('location', document.getElementById('location').value);
                
                const companySize = document.getElementById('companySize').value;
                if (companySize) {
                    formData.append('companySize', companySize);
                }
                
                const foundingYear = document.getElementById('foundingYear').value;
                if (foundingYear) {
                    formData.append('foundingYear', foundingYear);
                }
                
                formData.append('targetAudience', document.getElementById('targetAudience').value);
                formData.append('campaignGoals', document.getElementById('campaignGoals').value);
                formData.append('marketingBudget', document.getElementById('marketingBudget').value);
                
                // Add logo file if selected
                const logoUpload = document.getElementById('logoUpload');
                if (logoUpload.files.length > 0) {
                    formData.append('logo', logoUpload.files[0]);
                }
                
                // Show loading state
                const submitBtn = brandProfileForm.querySelector('button[type="submit"]');
                const originalBtnText = submitBtn.innerHTML;
                submitBtn.disabled = true;
                submitBtn.innerHTML = '<i class="fas fa-spinner fa-spin"></i> Saving...';
                
                // Send data to server
                fetch('/api/brands/profile', {
                    method: 'POST',
                    body: formData
                })
                .then(response => {
                    if (!response.ok) {
                        throw new Error('Failed to save profile');
                    }
                    return response.json();
                })
                .then(data => {
                    console.log('Brand Profile saved:', data);
            
            // Show success message
            const messageContainer = document.getElementById('messageContainer');
            if (messageContainer) {
                        messageContainer.innerHTML = '<div class="success-message">Profile saved successfully!</div>';
            }
            
            // Redirect to dashboard after a short delay
            setTimeout(() => {
                        window.location.href = '/dashboard';
            }, 1500);
                })
                .catch(error => {
                    console.error('Error saving profile:', error);
                    
                    // Reset button state
                    submitBtn.disabled = false;
                    submitBtn.innerHTML = originalBtnText;
                    
                    // Show error message
                    const messageContainer = document.getElementById('messageContainer');
                    if (messageContainer) {
                        messageContainer.innerHTML = '<div class="error-message">Error saving profile. Please try again.</div>';
                    }
                });
        });
    }
    
    // Handle Creator Profile Form
    const creatorProfileForm = document.getElementById('creatorProfileForm');
    if (creatorProfileForm) {
            // Load existing profile data if available
            loadCreatorProfileData(currentUser.id);
            
            // Pre-fill nickname if available from session
            if (currentUser && currentUser.role === 'CREATOR') {
            const nicknameInput = document.getElementById('creatorNickname');
            if (nicknameInput && !nicknameInput.value) {
                    nicknameInput.value = currentUser.name || '';
            }
        }
        
        creatorProfileForm.addEventListener('submit', function(e) {
            e.preventDefault();
            
                // Create FormData object for file upload
                const formData = new FormData();
                
                // Add form fields to FormData
                formData.append('nickname', document.getElementById('creatorNickname').value);
                formData.append('category', document.getElementById('creatorCategory').value);
                formData.append('website', document.getElementById('creatorWebsite').value);
                formData.append('bio', document.getElementById('creatorBio').value);
                
                // Social media platforms
                formData.append('instagramHandle', document.getElementById('instagramHandle').value);
                const instagramFollowers = document.getElementById('instagramFollowers').value;
                if (instagramFollowers) {
                    formData.append('instagramFollowers', instagramFollowers);
                }
                
                formData.append('tiktokHandle', document.getElementById('tiktokHandle').value);
                const tiktokFollowers = document.getElementById('tiktokFollowers').value;
                if (tiktokFollowers) {
                    formData.append('tiktokFollowers', tiktokFollowers);
                }
                
                formData.append('youtubeChannel', document.getElementById('youtubeChannel').value);
                const youtubeSubscribers = document.getElementById('youtubeSubscribers').value;
                if (youtubeSubscribers) {
                    formData.append('youtubeSubscribers', youtubeSubscribers);
                }
                
                formData.append('twitterHandle', document.getElementById('twitterHandle').value);
                const twitterFollowers = document.getElementById('twitterFollowers').value;
                if (twitterFollowers) {
                    formData.append('twitterFollowers', twitterFollowers);
                }
                
                // Additional information
                formData.append('ratePerPost', document.getElementById('ratePerPost').value);
                formData.append('contentTags', document.getElementById('contentTags').value);
                
                // Add profile photo if selected
                const profilePhotoUpload = document.getElementById('profilePhotoUpload');
                if (profilePhotoUpload && profilePhotoUpload.files.length > 0) {
                    formData.append('profilePhoto', profilePhotoUpload.files[0]);
                }
                
                // Add portfolio images if selected
                const portfolioUpload = document.getElementById('portfolioUpload');
                if (portfolioUpload && portfolioUpload.files.length > 0) {
                    for (let i = 0; i < portfolioUpload.files.length; i++) {
                        formData.append('portfolioImages', portfolioUpload.files[i]);
                    }
                }
                
                // Show loading state
                const submitBtn = creatorProfileForm.querySelector('button[type="submit"]');
                const originalBtnText = submitBtn.innerHTML;
                submitBtn.disabled = true;
                submitBtn.innerHTML = '<i class="fas fa-spinner fa-spin"></i> Saving...';
                
                // Send data to server
                fetch('/api/creators/profile', {
                    method: 'POST',
                    body: formData
                })
                .then(response => {
                    if (!response.ok) {
                        throw new Error('Failed to save profile');
                    }
                    return response.json();
                })
                .then(data => {
                    console.log('Creator Profile saved:', data);
            
            // Show success message
            const messageContainer = document.getElementById('messageContainer');
            if (messageContainer) {
                        messageContainer.innerHTML = '<div class="success-message">Profile saved successfully!</div>';
            }
            
            // Redirect to dashboard after a short delay
            setTimeout(() => {
                        window.location.href = '/dashboard';
            }, 1500);
                })
                .catch(error => {
                    console.error('Error saving profile:', error);
                    
                    // Reset button state
                    submitBtn.disabled = false;
                    submitBtn.innerHTML = originalBtnText;
                    
                    // Show error message
                    const messageContainer = document.getElementById('messageContainer');
                    if (messageContainer) {
                        messageContainer.innerHTML = '<div class="error-message">Error saving profile. Please try again.</div>';
                    }
                });
        });
        
        // Handle portfolio image preview
        const portfolioUpload = document.getElementById('portfolioUpload');
        if (portfolioUpload) {
            portfolioUpload.addEventListener('change', function() {
                displayPortfolioImagePreviews(this.files);
            });
        }
    }
    }
    
    // Function to display portfolio image previews
    function displayPortfolioImagePreviews(files) {
        // Create preview container if it doesn't exist
        let previewContainer = document.querySelector('.portfolio-preview');
        if (!previewContainer) {
            previewContainer = document.createElement('div');
            previewContainer.className = 'portfolio-preview';
            document.querySelector('.file-upload-label').after(previewContainer);
        } else {
            // Clear existing previews
            previewContainer.innerHTML = '';
        }
        
        // Add preview for each file
        for (let i = 0; i < files.length; i++) {
            const file = files[i];
            if (!file.type.startsWith('image/')) continue;
            
            const reader = new FileReader();
            reader.onload = function(e) {
                const preview = document.createElement('div');
                preview.className = 'portfolio-image-preview';
                preview.innerHTML = `
                    <img src="${e.target.result}" alt="Portfolio Image">
                    <span class="remove-image" data-index="${i}">×</span>
                `;
                previewContainer.appendChild(preview);
                
                // Add event listener to remove button
                preview.querySelector('.remove-image').addEventListener('click', function() {
                    preview.remove();
                });
            };
            reader.readAsDataURL(file);
        }
    }
    
    // Function to load brand profile data from server
    function loadBrandProfileData(userId) {
        fetch(`/api/brands/profile`)
            .then(response => {
                if (!response.ok) {
                    // If 404, it means profile doesn't exist yet, which is fine
                    if (response.status === 404) {
                        return null;
                    }
                    throw new Error('Failed to load profile');
                }
                return response.json();
            })
            .then(profileData => {
                if (!profileData) return;
                
                // Fill form fields with profile data
                document.getElementById('companyName').value = profileData.companyName || '';
                document.getElementById('industry').value = profileData.industry || '';
                document.getElementById('companyWebsite').value = profileData.companyWebsite || '';
                document.getElementById('companyDescription').value = profileData.companyDescription || '';
                document.getElementById('location').value = profileData.location || '';
                document.getElementById('companySize').value = profileData.companySize || '';
                document.getElementById('foundingYear').value = profileData.foundingYear || '';
                document.getElementById('targetAudience').value = profileData.targetAudience || '';
                document.getElementById('campaignGoals').value = profileData.campaignGoals || '';
                document.getElementById('marketingBudget').value = profileData.marketingBudget || '';
                
                // Display logo if available
                if (profileData.logoUrl) {
                    const logoPreview = document.getElementById('logoPreview');
                    if (logoPreview) {
                        logoPreview.innerHTML = `<img src="${profileData.logoUrl}" alt="Company Logo">`;
                    }
                }
            })
            .catch(error => {
                console.error('Error loading profile:', error);
            });
    }
    
    // Function to load creator profile data from server
    function loadCreatorProfileData(userId) {
        fetch(`/api/creators/profile`)
            .then(response => {
                if (!response.ok) {
                    // If 404, it means profile doesn't exist yet, which is fine
                    if (response.status === 404) {
                        return null;
                    }
                    throw new Error('Failed to load profile');
                }
                return response.json();
            })
            .then(profileData => {
                if (!profileData) return;
                
                // Fill form fields with profile data
                document.getElementById('creatorNickname').value = profileData.nickname || '';
                document.getElementById('creatorCategory').value = profileData.category || '';
                document.getElementById('creatorWebsite').value = profileData.website || '';
                document.getElementById('creatorBio').value = profileData.bio || '';
                
                // Social media
                document.getElementById('instagramHandle').value = profileData.instagramHandle || '';
                document.getElementById('instagramFollowers').value = profileData.instagramFollowers || '';
                document.getElementById('tiktokHandle').value = profileData.tiktokHandle || '';
                document.getElementById('tiktokFollowers').value = profileData.tiktokFollowers || '';
                document.getElementById('youtubeChannel').value = profileData.youtubeChannel || '';
                document.getElementById('youtubeSubscribers').value = profileData.youtubeSubscribers || '';
                document.getElementById('twitterHandle').value = profileData.twitterHandle || '';
                document.getElementById('twitterFollowers').value = profileData.twitterFollowers || '';
                
                // Additional info
                document.getElementById('ratePerPost').value = profileData.ratePerPost || '';
                document.getElementById('contentTags').value = profileData.contentTags || '';
                
                // Display profile photo if available
                if (profileData.profilePhotoUrl) {
                    const profilePhotoPreview = document.getElementById('profilePhotoPreview');
                    if (profilePhotoPreview) {
                        profilePhotoPreview.innerHTML = `<img src="${profileData.profilePhotoUrl}" alt="Profile Photo">`;
                    }
                }
                
                // Display portfolio images if available
                if (profileData.portfolioImages && profileData.portfolioImages.length > 0) {
                    const portfolioPreview = document.querySelector('.portfolio-preview');
                    if (portfolioPreview) {
                        portfolioPreview.innerHTML = '';
                        profileData.portfolioImages.forEach((imageUrl, index) => {
                            const preview = document.createElement('div');
                            preview.className = 'portfolio-image-preview';
                            preview.innerHTML = `
                                <img src="${imageUrl}" alt="Portfolio Image">
                                <span class="remove-image" data-index="${index}">×</span>
                            `;
                            portfolioPreview.appendChild(preview);
                            
                            // Add event listener to remove button
                            preview.querySelector('.remove-image').addEventListener('click', function() {
                                preview.remove();
                            });
                        });
                    }
                }
            })
            .catch(error => {
                console.error('Error loading profile:', error);
            });
    }
}); 
