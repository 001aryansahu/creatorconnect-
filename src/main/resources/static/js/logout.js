document.addEventListener('DOMContentLoaded', function() {
    // Get the logout form
    const logoutForm = document.getElementById('logoutForm');
    
    if (logoutForm) {
        // Add event listener to the logout form
        logoutForm.addEventListener('submit', function(event) {
            // Prevent the default form submission
            event.preventDefault();
            
            // Show confirmation dialog
            if (confirm('Are you sure you want to logout?')) {
                // If confirmed, submit the form
                this.submit();
            }
        });
        
        // Also handle the logout button click directly
        const logoutBtn = document.querySelector('.logout-btn');
        if (logoutBtn) {
            logoutBtn.addEventListener('click', function(event) {
                // The form's submit event will handle this
                // This is just a fallback in case the form event doesn't trigger
                if (!event.target.closest('form').hasAttribute('data-submitting')) {
                    event.target.closest('form').setAttribute('data-submitting', 'true');
                }
            });
        }
    }
}); 