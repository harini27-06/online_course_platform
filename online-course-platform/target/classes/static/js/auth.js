// Authentication related functions

class AuthService {
    static async login(email, password) {
        try {
            // Since we don't have a dedicated auth endpoint, we'll find the user
            const users = await apiCall('/users');
            const user = users.find(u => u.email === email);
            
            if (!user) {
                throw new Error('User not found');
            }
            
            // In a real app, password would be verified on the server
            // For demo purposes, we'll just check if password is provided
            if (!password) {
                throw new Error('Password required');
            }
            
            UserManager.setCurrentUser(user);
            return user;
        } catch (error) {
            throw error;
        }
    }
    
    static async register(userData) {
        try {
            const newUser = await apiCall('/users', {
                method: 'POST',
                body: JSON.stringify(userData)
            });
            
            return newUser;
        } catch (error) {
            throw error;
        }
    }
    
    static logout() {
        UserManager.logout();
    }
    
    static isAuthenticated() {
        return UserManager.isLoggedIn();
    }
    
    static getCurrentUser() {
        return UserManager.getCurrentUser();
    }
    
    static hasRole(role) {
        return UserManager.hasRole(role);
    }
}

// Export for use in other files
window.AuthService = AuthService;