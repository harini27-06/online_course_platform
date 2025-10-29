// API Base URL
const API_BASE_URL = 'http://localhost:8086/api';

// Utility Functions
function showMessage(message, type = 'success') {
    const messageDiv = document.createElement('div');
    messageDiv.className = `alert alert-${type}`;
    messageDiv.textContent = message;
    messageDiv.style.cssText = `
        position: fixed;
        top: 20px;
        right: 20px;
        padding: 15px;
        border-radius: 5px;
        z-index: 1000;
        background: ${type === 'success' ? '#d4edda' : '#f8d7da'};
        color: ${type === 'success' ? '#155724' : '#721c24'};
        border: 1px solid ${type === 'success' ? '#c3e6cb' : '#f5c6cb'};
    `;
    
    document.body.appendChild(messageDiv);
    
    setTimeout(() => {
        messageDiv.remove();
    }, 3000);
}

// API Helper Functions
async function apiCall(endpoint, options = {}) {
    try {
        const response = await fetch(`${API_BASE_URL}${endpoint}`, {
            headers: {
                'Content-Type': 'application/json',
                ...options.headers
            },
            ...options
        });
        
        if (!response.ok) {
            throw new Error(`HTTP error! status: ${response.status}`);
        }
        
        return await response.json();
    } catch (error) {
        console.error('API call failed:', error);
        showMessage('An error occurred. Please try again.', 'error');
        throw error;
    }
}

// User Management
class UserManager {
    static currentUser = null;
    
    static setCurrentUser(user) {
        this.currentUser = user;
        localStorage.setItem('currentUser', JSON.stringify(user));
    }
    
    static getCurrentUser() {
        if (!this.currentUser) {
            const stored = localStorage.getItem('currentUser');
            this.currentUser = stored ? JSON.parse(stored) : null;
        }
        return this.currentUser;
    }
    
    static logout() {
        this.currentUser = null;
        localStorage.removeItem('currentUser');
        window.location.href = '/login';
    }
    
    static isLoggedIn() {
        return this.getCurrentUser() !== null;
    }
    
    static hasRole(role) {
        const user = this.getCurrentUser();
        return user && user.role === role;
    }
}

// Form Validation
function validateForm(formData, rules) {
    const errors = {};
    
    for (const [field, rule] of Object.entries(rules)) {
        const value = formData[field];
        
        if (rule.required && (!value || value.trim() === '')) {
            errors[field] = `${field} is required`;
        }
        
        if (rule.minLength && value && value.length < rule.minLength) {
            errors[field] = `${field} must be at least ${rule.minLength} characters`;
        }
        
        if (rule.email && value && !/\S+@\S+\.\S+/.test(value)) {
            errors[field] = 'Please enter a valid email address';
        }
    }
    
    return errors;
}

// Initialize page based on current location
document.addEventListener('DOMContentLoaded', function() {
    const path = window.location.pathname;
    
    // Update navigation active state
    const navLinks = document.querySelectorAll('.nav-links a');
    navLinks.forEach(link => {
        if (link.getAttribute('href') === path) {
            link.style.fontWeight = 'bold';
        }
    });
    
    // Check authentication for protected pages
    const protectedPages = ['/dashboard', '/courses', '/admin'];
    if (protectedPages.includes(path) && !UserManager.isLoggedIn()) {
        window.location.href = '/login';
    }
    
    // Role-based access control
    if (path === '/admin' && !UserManager.hasRole('ADMIN')) {
        showMessage('Access denied. Admin privileges required.', 'error');
        window.location.href = '/dashboard';
    }
});

// Export for use in other files
window.UserManager = UserManager;
window.apiCall = apiCall;
window.showMessage = showMessage;
window.validateForm = validateForm;