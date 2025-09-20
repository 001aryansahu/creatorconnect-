document.addEventListener('DOMContentLoaded', function() {
    // File upload preview
    const campaignImage = document.getElementById('campaignImage');
    const imagePreview = document.getElementById('imagePreview');
    
    if (campaignImage && imagePreview) {
        campaignImage.addEventListener('change', function() {
            if (this.files && this.files[0]) {
                const reader = new FileReader();
                
                reader.onload = function(e) {
                    // Clear previous preview
                    imagePreview.innerHTML = '';
                    
                    // Create preview image
                    const img = document.createElement('img');
                    img.src = e.target.result;
                    img.className = 'preview-image';
                    
                    // Create remove button
                    const removeBtn = document.createElement('button');
                    removeBtn.type = 'button';
                    removeBtn.className = 'remove-image';
                    removeBtn.innerHTML = '<i class="fas fa-times"></i>';
                    removeBtn.addEventListener('click', function() {
                        imagePreview.innerHTML = '';
                        campaignImage.value = '';
                    });
                    
                    // Add elements to preview
                    imagePreview.appendChild(img);
                    imagePreview.appendChild(removeBtn);
                };
                
                reader.readAsDataURL(this.files[0]);
            }
        });
    }
    
    // Form validation and submission
    const campaignForm = document.getElementById('campaignForm');
    
    if (campaignForm) {
        campaignForm.addEventListener('submit', function(e) {
            e.preventDefault(); // Prevent default form submission
            
            // Get required fields
            const campaignName = document.getElementById('campaignName');
            const campaignDescription = document.getElementById('campaignDescription');
            const campaignBudget = document.getElementById('campaignBudget');
            const campaignCategory = document.getElementById('campaignCategory');
            const campaignDeadline = document.getElementById('campaignDeadline');
            
            // Validate required fields
            let isValid = true;
            
            if (!campaignName.value.trim()) {
                markInvalid(campaignName, 'Campaign name is required');
                isValid = false;
            } else {
                markValid(campaignName);
            }
            
            if (!campaignDescription.value.trim()) {
                markInvalid(campaignDescription, 'Campaign description is required');
                isValid = false;
            } else {
                markValid(campaignDescription);
            }
            
            if (!campaignBudget.value || campaignBudget.value <= 0) {
                markInvalid(campaignBudget, 'Valid budget amount is required');
                isValid = false;
            } else {
                markValid(campaignBudget);
            }
            
            if (!campaignCategory.value) {
                markInvalid(campaignCategory, 'Category is required');
                isValid = false;
            } else {
                markValid(campaignCategory);
            }
            
            if (!campaignDeadline.value) {
                markInvalid(campaignDeadline, 'Application deadline is required');
                isValid = false;
            } else {
                // Check if deadline is in the future
                const deadlineDate = new Date(campaignDeadline.value);
                const today = new Date();
                today.setHours(0, 0, 0, 0);
                
                if (deadlineDate < today) {
                    markInvalid(campaignDeadline, 'Deadline must be in the future');
                    isValid = false;
                } else {
                    markValid(campaignDeadline);
                }
            }
            
            // If form is valid, submit it
            if (isValid) {
                // Create FormData object to handle file uploads
                const formData = new FormData(campaignForm);
                
                // Show loading state
                const submitBtn = campaignForm.querySelector('button[type="submit"]');
                const originalBtnText = submitBtn.innerHTML;
                submitBtn.disabled = true;
                submitBtn.innerHTML = '<i class="fas fa-spinner fa-spin"></i> Submitting...';
                
                // Submit form data to server
                fetch('/api/campaigns', {
                    method: 'POST',
                    body: formData
                })
                .then(response => {
                    if (!response.ok) {
                        throw new Error('Server returned ' + response.status);
                    }
                    return response.json();
                })
                .then(data => {
                // Show success message
                showNotification('Campaign created successfully!', 'success');
                
                    // Redirect to campaigns page after a short delay
                setTimeout(() => {
                        window.location.href = '/campaigns';
                    }, 1500);
                })
                .catch(error => {
                    console.error('Error:', error);
                    showNotification('Failed to create campaign. Please try again.', 'error');
                    
                    // Reset button state
                    submitBtn.disabled = false;
                    submitBtn.innerHTML = originalBtnText;
                });
            } else {
                // Scroll to first error
                const firstError = document.querySelector('.form-group.error');
                if (firstError) {
                    firstError.scrollIntoView({ behavior: 'smooth', block: 'center' });
                }
            }
        });
    }
    
    // Helper functions for form validation
    function markInvalid(element, message) {
        const formGroup = element.closest('.form-group');
        formGroup.classList.add('error');
        
        // Add or update error message
        let errorMessage = formGroup.querySelector('.error-message');
        if (!errorMessage) {
            errorMessage = document.createElement('div');
            errorMessage.className = 'error-message';
            formGroup.appendChild(errorMessage);
        }
        errorMessage.textContent = message;
    }
    
    function markValid(element) {
        const formGroup = element.closest('.form-group');
        formGroup.classList.remove('error');
        
        // Remove error message if exists
        const errorMessage = formGroup.querySelector('.error-message');
        if (errorMessage) {
            errorMessage.remove();
        }
    }
    
    // Show notification function
    function showNotification(message, type) {
        // Remove any existing notifications
        const existingNotifications = document.querySelectorAll('.flash-message');
        existingNotifications.forEach(notification => {
            notification.remove();
        });
        
        // Create notification element
        const notification = document.createElement('div');
        notification.className = `flash-message ${type}`;
        
        // Add message and close button
        notification.innerHTML = `
            <div class="message">${message}</div>
            <span class="close-btn">&times;</span>
        `;
        
        // Add to document
        document.body.appendChild(notification);

        // Add close button functionality
        const closeBtn = notification.querySelector('.close-btn');
        closeBtn.addEventListener('click', function() {
            notification.classList.add('fade-out');
            setTimeout(() => {
                notification.remove();
            }, 500);
        });
        
        // Auto-hide after 5 seconds
        setTimeout(() => {
            notification.classList.add('fade-out');
            setTimeout(() => {
                notification.remove();
            }, 500);
        }, 5000);
    }
    
    // Tags input handling
    const campaignTags = document.getElementById('campaignTags');
    
    if (campaignTags) {
        // Create hidden input for storing tags
        const hiddenTagsInput = document.createElement('input');
        hiddenTagsInput.type = 'hidden';
        hiddenTagsInput.name = 'tagsArray';
        campaignTags.parentNode.appendChild(hiddenTagsInput);
        
        // Create tags container
        const tagsContainer = document.createElement('div');
        tagsContainer.className = 'tags-container';
        campaignTags.parentNode.insertBefore(tagsContainer, campaignTags.nextSibling);
        
        campaignTags.addEventListener('keydown', function(e) {
            if (e.key === 'Enter' || e.key === ',') {
                e.preventDefault();
                
                const value = this.value.trim();
                if (value) {
                    // Add tag
                    addTag(value);
                    this.value = '';
                }
            }
        });
        
        // Add tag when input loses focus
        campaignTags.addEventListener('blur', function() {
            const value = this.value.trim();
            if (value) {
                addTag(value);
                this.value = '';
            }
        });
        
        function addTag(text) {
            // Create tag element
            const tag = document.createElement('span');
            tag.className = 'tag';
            tag.textContent = text;
            
            // Create remove button
            const removeBtn = document.createElement('i');
            removeBtn.className = 'fas fa-times remove-tag';
            removeBtn.addEventListener('click', function() {
                tag.remove();
                updateHiddenTagsInput();
            });
            
            // Add remove button to tag
            tag.appendChild(removeBtn);
            
            // Add tag to container
            tagsContainer.appendChild(tag);
            
            // Update hidden input with all tags
            updateHiddenTagsInput();
        }
        
        function updateHiddenTagsInput() {
            const tags = Array.from(document.querySelectorAll('.tag')).map(tag => {
                // Get text content without the "×" button
                return tag.textContent.replace('×', '').trim();
            });
            
            // Update the hidden input value with comma-separated tags
            hiddenTagsInput.value = tags.join(',');
            
            // Also update the visible input for form submission
            campaignTags.value = tags.join(', ');
        }
    }
}); 