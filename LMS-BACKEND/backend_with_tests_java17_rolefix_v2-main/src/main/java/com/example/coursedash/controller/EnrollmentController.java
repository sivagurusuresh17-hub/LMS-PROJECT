package com.example.coursedash.controller;

import com.example.coursedash.model.Course;
import com.example.coursedash.model.Enrollment;
import com.example.coursedash.model.User;
import com.example.coursedash.repository.CourseRepository;
import com.example.coursedash.repository.EnrollmentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/courses")
public class EnrollmentController {

    private final CourseRepository courseRepo;
    private final EnrollmentRepository enrollmentRepo;

    public EnrollmentController(CourseRepository courseRepo, EnrollmentRepository enrollmentRepo) {
        this.courseRepo = courseRepo;
        this.enrollmentRepo = enrollmentRepo;
    }

    @PostMapping("/{courseId}/enroll")
    @PreAuthorize("hasAuthority('ROLE_STUDENT')")
    public ResponseEntity<?> enroll(@PathVariable UUID courseId, Authentication auth) {
        User s = (User) auth.getPrincipal();
        Optional<Course> c = courseRepo.findById(courseId);
        if (c.isEmpty()) return ResponseEntity.status(404).body(Map.of("message","course not found"));
        Course course = c.get();
        if (enrollmentRepo.existsByCourseAndStudent(course, s)) {
            return ResponseEntity.status(409).body(Map.of("message","already enrolled"));
        }
        Enrollment e = new Enrollment();
        e.setCourse(course); e.setStudent(s);
        enrollmentRepo.save(e);
        return ResponseEntity.ok(Map.of("message","enrolled"));
    }

    @GetMapping("/enrollments/me")
    @PreAuthorize("hasAuthority('ROLE_STUDENT')")
    public ResponseEntity<?> myEnrollments(Authentication auth) {
        User s = (User) auth.getPrincipal();
        return ResponseEntity.ok(enrollmentRepo.findByStudent(s));
    }
}
