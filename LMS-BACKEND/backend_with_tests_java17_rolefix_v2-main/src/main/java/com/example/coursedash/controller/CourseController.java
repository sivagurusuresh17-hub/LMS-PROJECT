package com.example.coursedash.controller;

import com.example.coursedash.model.Course;
import com.example.coursedash.model.User;
import com.example.coursedash.repository.CourseRepository;
import com.example.coursedash.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseRepository courseRepo;
    private final UserRepository userRepo;

    public CourseController(CourseRepository courseRepo, UserRepository userRepo) {
        this.courseRepo = courseRepo;
        this.userRepo = userRepo;
    }

    // Get all courses
    @GetMapping
    public ResponseEntity<?> list() {
        List<Course> courses = courseRepo.findAll();
        return ResponseEntity.ok(courses);
    }

    // Get a single course by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable UUID id) {
        return courseRepo.findById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("message", "Course not found")));
    }

    // Create a new course (only INSTRUCTORs can create)
    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_INSTRUCTOR')")
    public ResponseEntity<?> create(@RequestBody Course req, Authentication auth) {
        if (auth == null || auth.getName() == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Unauthorized"));
        }

        Optional<User> optionalUser = userRepo.findByEmail(auth.getName());
        if (optionalUser.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "User not found"));
        }

        User instructor = optionalUser.get();
        req.setInstructor(instructor);

        // Generate slug
        String title = req.getTitle() == null ? "course" : req.getTitle();
        req.setSlug(title.toLowerCase().replaceAll("[^a-z0-9]+", "-"));

        Course saved = courseRepo.save(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // Delete a course (allowed for ADMIN or the course INSTRUCTOR)
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_INSTRUCTOR') or hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<?> delete(@PathVariable UUID id, Authentication auth) {
        Optional<Course> courseOpt = courseRepo.findById(id);
        if (courseOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "Course not found"));
        }

        if (auth == null || auth.getName() == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Unauthorized"));
        }

        Optional<User> optionalUser = userRepo.findByEmail(auth.getName());
        if (optionalUser.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "User not found"));
        }

        User currentUser = optionalUser.get();
        Course course = courseOpt.get();

        boolean isAdmin = currentUser.getRole() != null
                && "ROLE_ADMIN".equals(currentUser.getRole().name());
        boolean isOwner = course.getInstructor() != null
                && course.getInstructor().getId() != null
                && course.getInstructor().getId().equals(currentUser.getId());

        if (isAdmin || isOwner) {
            courseRepo.delete(course);
            return ResponseEntity.ok(Map.of("message", "deleted"));
        }

        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(Map.of("message", "not owner"));
    }
}
