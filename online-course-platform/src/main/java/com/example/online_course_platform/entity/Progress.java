package com.example.online_course_platform.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "progress")
public class Progress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "enrollment_id")
    private Enrollment enrollment;

    private int completionPercentage; // 0 - 100
    private double assessmentScore;   // optional field
    private String status;            // e.g. "In Progress", "Completed", "Not Started"

    public Progress() {
        this.status = "Not Started";
        this.completionPercentage = 0;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Enrollment getEnrollment() { return enrollment; }
    public void setEnrollment(Enrollment enrollment) { this.enrollment = enrollment; }

    public int getCompletionPercentage() { return completionPercentage; }
    public void setCompletionPercentage(int completionPercentage) { this.completionPercentage = completionPercentage; }

    public double getAssessmentScore() { return assessmentScore; }
    public void setAssessmentScore(double assessmentScore) { this.assessmentScore = assessmentScore; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

