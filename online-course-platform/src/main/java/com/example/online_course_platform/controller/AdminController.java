package com.example.online_course_platform.controller;

import com.example.online_course_platform.entity.Course;
import com.example.online_course_platform.entity.Enrollment;
import com.example.online_course_platform.entity.Feedback;
import com.example.online_course_platform.entity.User;
import com.example.online_course_platform.service.CourseService;
import com.example.online_course_platform.service.EnrollmentService;
import com.example.online_course_platform.service.FeedbackService;
import com.example.online_course_platform.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private UserService userService;

    @Autowired
    private CourseService courseService;

    @Autowired
    private EnrollmentService enrollmentService;

    @Autowired
    private FeedbackService feedbackService;


    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    

    @GetMapping("/courses")
    public ResponseEntity<List<Course>> getAllCourses() {
        return ResponseEntity.ok(courseService.getAllCourses());
    }

    @DeleteMapping("/courses/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return ResponseEntity.noContent().build();
    }

    

    @GetMapping("/enrollments")
    public ResponseEntity<List<Enrollment>> getAllEnrollments() {
        return ResponseEntity.ok(enrollmentService.getAllEnrollments());
    }

    

    @GetMapping("/feedback")
    public ResponseEntity<List<Feedback>> getAllFeedback() {
        return ResponseEntity.ok(feedbackService.getAllFeedback());
    }

    @PostMapping("/create-admin")
    public ResponseEntity<User> createAdmin(@RequestBody User adminUser) {
        adminUser.setRole(com.example.online_course_platform.entity.Role.ADMIN);
        User createdAdmin = userService.createUser(adminUser);
        return ResponseEntity.ok(createdAdmin);
    }
}
