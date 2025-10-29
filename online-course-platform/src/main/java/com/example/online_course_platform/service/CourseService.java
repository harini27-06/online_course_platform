package com.example.online_course_platform.service;

import com.example.online_course_platform.entity.Course;
import com.example.online_course_platform.repository.CourseRepository;
import com.example.online_course_platform.repository.EnrollmentRepository;
import com.example.online_course_platform.repository.FeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;
    
    @Autowired
    private EnrollmentRepository enrollmentRepository;
    
    @Autowired
    private FeedbackRepository feedbackRepository;

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Optional<Course> getCourseById(Long id) {
        return courseRepository.findById(id);
    }

    public Course createCourse(Course course) {
        return courseRepository.save(course);
    }

    public Course updateCourse(Long id, Course updatedCourse) {
        Course course = courseRepository.findById(id).orElseThrow();
        course.setTitle(updatedCourse.getTitle());
        course.setDescription(updatedCourse.getDescription());
        course.setCategory(updatedCourse.getCategory());
        course.setDuration(updatedCourse.getDuration());
        course.setPrice(updatedCourse.getPrice());
        course.setInstructor(updatedCourse.getInstructor());
        return courseRepository.save(course);
    }

    @Transactional
    public void deleteCourse(Long id) {
        // Delete related feedback first
        feedbackRepository.deleteByCourseId(id);
        // Delete related enrollments
        enrollmentRepository.deleteByCourseId(id);
        // Finally delete the course
        courseRepository.deleteById(id);
    }
}
