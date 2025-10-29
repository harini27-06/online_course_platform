package com.example.online_course_platform.repository;

import com.example.online_course_platform.entity.Feedback;
import com.example.online_course_platform.entity.Course;
import com.example.online_course_platform.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
    List<Feedback> findByCourse(Course course);
    List<Feedback> findByStudent(User student);
    void deleteByCourseId(Long courseId);
}
