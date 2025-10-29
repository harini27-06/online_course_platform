package com.example.online_course_platform.controller;

import com.example.online_course_platform.entity.Certificate;
import com.example.online_course_platform.service.CertificateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/certificates")
public class CertificateController {

    @Autowired
    private CertificateService certificateService;

    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<Certificate>> getStudentCertificates(@PathVariable Long studentId) {
        // In a real app, you'd get the user from the service
        // For now, we'll handle this in the frontend
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Certificate> getCertificate(@PathVariable Long id) {
        return certificateService.getCertificateById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}