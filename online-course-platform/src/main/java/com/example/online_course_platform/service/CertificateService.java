package com.example.online_course_platform.service;

import com.example.online_course_platform.entity.Certificate;
import com.example.online_course_platform.entity.User;
import com.example.online_course_platform.entity.Course;
import com.example.online_course_platform.repository.CertificateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class CertificateService {

    @Autowired
    private CertificateRepository certificateRepository;

    public Certificate generateCertificate(User student, Course course) {
        // Check if certificate already exists
        Optional<Certificate> existing = certificateRepository.findByStudentAndCourse(student, course);
        if (existing.isPresent()) {
            return existing.get();
        }

        Certificate certificate = new Certificate();
        certificate.setStudent(student);
        certificate.setCourse(course);
        certificate.setCertificateNumber("CERT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        certificate.setIssuedDate(LocalDateTime.now());

        return certificateRepository.save(certificate);
    }

    public List<Certificate> getStudentCertificates(User student) {
        return certificateRepository.findByStudent(student);
    }

    public Optional<Certificate> getCertificateById(Long id) {
        return certificateRepository.findById(id);
    }
}