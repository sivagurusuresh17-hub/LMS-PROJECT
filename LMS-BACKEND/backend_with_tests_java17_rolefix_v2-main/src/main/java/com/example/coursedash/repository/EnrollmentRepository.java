package com.example.coursedash.repository;

import com.example.coursedash.model.Enrollment;
import com.example.coursedash.model.Course;
import com.example.coursedash.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;
import java.util.List;

public interface EnrollmentRepository extends JpaRepository<Enrollment, UUID> {
    boolean existsByCourseAndStudent(Course c, User s);
    List<Enrollment> findByStudent(User student);
    List<Enrollment> findByCourse(Course course);
}
