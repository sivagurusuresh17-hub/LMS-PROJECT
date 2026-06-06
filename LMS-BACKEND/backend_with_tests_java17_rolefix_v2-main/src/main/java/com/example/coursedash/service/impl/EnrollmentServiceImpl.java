package com.example.coursedash.service.impl;

import com.example.coursedash.model.Enrollment;
import com.example.coursedash.repository.EnrollmentRepository;
import com.example.coursedash.service.EnrollmentService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class EnrollmentServiceImpl implements EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;

    public EnrollmentServiceImpl(EnrollmentRepository enrollmentRepository) {
        this.enrollmentRepository = enrollmentRepository;
    }

    @Override
    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepository.findAll();
    }

    @Override
    public Enrollment getById(UUID id) {
        return enrollmentRepository.findById(id).orElseThrow(() -> new RuntimeException("Enrollment not found"));
    }

    @Override
    public Enrollment createEnrollment(Enrollment e) {
        return enrollmentRepository.save(e);
    }
}
