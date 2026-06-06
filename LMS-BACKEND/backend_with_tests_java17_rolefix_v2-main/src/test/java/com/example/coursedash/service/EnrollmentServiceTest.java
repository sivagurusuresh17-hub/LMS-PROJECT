package com.example.coursedash.service;

import com.example.coursedash.model.Enrollment;
import com.example.coursedash.repository.EnrollmentRepository;
import com.example.coursedash.service.impl.EnrollmentServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EnrollmentServiceTest {

    @Mock
    EnrollmentRepository enrollmentRepository;

    @InjectMocks
    EnrollmentServiceImpl enrollmentService;

    @Test
    void getAllEnrollments_returnsAll() {
        Enrollment e1 = new Enrollment();
        Enrollment e2 = new Enrollment();
        when(enrollmentRepository.findAll()).thenReturn(List.of(e1, e2));

        java.util.List<com.example.coursedash.model.Enrollment> res = enrollmentService.getAllEnrollments();
        assertEquals(2, res.size());
        verify(enrollmentRepository).findAll();
    }

    @Test
    void createEnrollment_saves() {
        Enrollment e = new Enrollment();
        when(enrollmentRepository.save(e)).thenReturn(e);

        com.example.coursedash.model.Enrollment saved = enrollmentService.createEnrollment(e);
        assertSame(e, saved);
        verify(enrollmentRepository).save(e);
    }
}
