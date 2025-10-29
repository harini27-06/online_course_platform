// Course related API functions

class CourseService {
    static async getAllCourses() {
        return await apiCall('/courses');
    }
    
    static async getCourseById(id) {
        return await apiCall(`/courses/${id}`);
    }
    
    static async createCourse(courseData) {
        return await apiCall('/courses', {
            method: 'POST',
            body: JSON.stringify(courseData)
        });
    }
    
    static async updateCourse(id, courseData) {
        return await apiCall(`/courses/${id}`, {
            method: 'PUT',
            body: JSON.stringify(courseData)
        });
    }
    
    static async deleteCourse(id) {
        return await apiCall(`/courses/${id}`, {
            method: 'DELETE'
        });
    }
    
    static async enrollInCourse(courseId, studentId) {
        const enrollmentData = {
            student: { id: studentId },
            course: { id: courseId },
            enrollmentDate: new Date().toISOString(),
            status: 'ACTIVE'
        };
        
        return await apiCall('/enrollments', {
            method: 'POST',
            body: JSON.stringify(enrollmentData)
        });
    }
    
    static async getEnrollments() {
        return await apiCall('/admin/enrollments');
    }
    
    static async getUserEnrollments(userId) {
        const allEnrollments = await this.getEnrollments();
        return allEnrollments.filter(e => e.student.id === userId);
    }
    
    static async submitFeedback(feedbackData) {
        return await apiCall('/feedback', {
            method: 'POST',
            body: JSON.stringify(feedbackData)
        });
    }
    
    static async getCourseFeedback(courseId) {
        const allFeedback = await apiCall('/admin/feedback');
        return allFeedback.filter(f => f.course.id == courseId);
    }
}

// Export for use in other files
window.CourseService = CourseService;