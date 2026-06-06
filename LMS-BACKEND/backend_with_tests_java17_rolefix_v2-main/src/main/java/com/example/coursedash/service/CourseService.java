package com.example.coursedash.service;

import com.example.coursedash.model.Course;
import java.util.List;
import java.util.UUID;

public interface CourseService {
    List<Course> listAllCourses();
    Course getCourseById(UUID id);
    Course createCourse(Course c);
    Course updateCourse(UUID id, Course c);
    Course publishCourse(UUID id, boolean publish);
}
