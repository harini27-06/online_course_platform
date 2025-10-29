package com.example.online_course_platform.repository;

import com.example.online_course_platform.entity.Enrollment;
import com.example.online_course_platform.entity.User;
import com.example.online_course_platform.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    List<Enrollment> findByStudent(User student);
    List<Enrollment> findByCourse(Course course);
    void deleteByCourseId(Long courseId);
}
