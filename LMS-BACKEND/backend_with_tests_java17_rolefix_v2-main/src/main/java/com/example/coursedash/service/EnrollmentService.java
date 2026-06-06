package com.example.coursedash.service;

import com.example.coursedash.model.Enrollment;
import java.util.List;
import java.util.UUID;

public interface EnrollmentService {
    List<Enrollment> getAllEnrollments();
    Enrollment getById(UUID id);
    Enrollment createEnrollment(Enrollment e);
}
