package com.example.coursedash.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "enrollments", uniqueConstraints = {@UniqueConstraint(columnNames = {"course_id","student_id"})})
public class Enrollment {
    @Id @GeneratedValue private UUID id;

    @ManyToOne @JoinColumn(name = "course_id") private Course course;
    @ManyToOne @JoinColumn(name = "student_id") private User student;

    private Instant enrolledAt = Instant.now();

    public Enrollment(){}

    public UUID getId(){return id;}
    public void setId(UUID id){this.id = id;}
    public Course getCourse(){return course;}
    public void setCourse(Course course){this.course = course;}
    public User getStudent(){return student;}
    public void setStudent(User student){this.student = student;}
    public Instant getEnrolledAt(){return enrolledAt;}
    public void setEnrolledAt(Instant enrolledAt){this.enrolledAt = enrolledAt;}
}
