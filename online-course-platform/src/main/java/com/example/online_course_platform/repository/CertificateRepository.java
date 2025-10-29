package com.example.online_course_platform.repository;

import com.example.online_course_platform.entity.Certificate;
import com.example.online_course_platform.entity.User;
import com.example.online_course_platform.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface CertificateRepository extends JpaRepository<Certificate, Long> {
    List<Certificate> findByStudent(User student);
    Optional<Certificate> findByStudentAndCourse(User student, Course course);
}