package com.example.online_course_platform.repository;

import com.example.online_course_platform.entity.Progress;
import com.example.online_course_platform.entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProgressRepository extends JpaRepository<Progress, Long> {
    List<Progress> findByEnrollment(Enrollment enrollment);
}
