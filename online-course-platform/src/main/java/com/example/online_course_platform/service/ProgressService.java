package com.example.online_course_platform.service;

import com.example.online_course_platform.entity.Progress;
import com.example.online_course_platform.entity.Enrollment;
import com.example.online_course_platform.repository.ProgressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProgressService {

    @Autowired
    private ProgressRepository progressRepository;

    public List<Progress> getAllProgress() {
        return progressRepository.findAll();
    }

    public Optional<Progress> getProgressById(Long id) {
        return progressRepository.findById(id);
    }

    public Progress createProgress(Progress progress) {
        return progressRepository.save(progress);
    }

    public Progress updateProgress(Long id, Progress updatedProgress) {
        Progress progress = progressRepository.findById(id).orElseThrow();
        progress.setCompletionPercentage(updatedProgress.getCompletionPercentage());
        progress.setAssessmentScore(updatedProgress.getAssessmentScore());
        progress.setStatus(updatedProgress.getStatus());
        return progressRepository.save(progress);
    }

    public void deleteProgress(Long id) {
        progressRepository.deleteById(id);
    }

    public List<Progress> getProgressByEnrollment(Enrollment enrollment) {
        return progressRepository.findByEnrollment(enrollment);
    }
}
