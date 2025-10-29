package com.example.online_course_platform.service;

import com.example.online_course_platform.entity.Feedback;
import com.example.online_course_platform.entity.Course;
import com.example.online_course_platform.entity.User;
import com.example.online_course_platform.repository.FeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FeedbackService {

    @Autowired
    private FeedbackRepository feedbackRepository;

    public List<Feedback> getAllFeedback() {
        return feedbackRepository.findAll();
    }

    public Optional<Feedback> getFeedbackById(Long id) {
        return feedbackRepository.findById(id);
    }

    public Feedback createFeedback(Feedback feedback) {
        return feedbackRepository.save(feedback);
    }

    public Feedback updateFeedback(Long id, Feedback updatedFeedback) {
        Feedback feedback = feedbackRepository.findById(id).orElseThrow();
        feedback.setRating(updatedFeedback.getRating());
        feedback.setComment(updatedFeedback.getComment());
        return feedbackRepository.save(feedback);
    }

    public void deleteFeedback(Long id) {
        feedbackRepository.deleteById(id);
    }

    public List<Feedback> getFeedbackByCourse(Course course) {
        return feedbackRepository.findByCourse(course);
    }

    public List<Feedback> getFeedbackByStudent(User student) {
        return feedbackRepository.findByStudent(student);
    }
}
