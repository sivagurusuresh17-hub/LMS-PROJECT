package com.example.coursedash.service.impl;

import com.example.coursedash.model.Course;
import com.example.coursedash.repository.CourseRepository;
import com.example.coursedash.service.CourseService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    public CourseServiceImpl(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public List<Course> listAllCourses() {
        return courseRepository.findAll();
    }

    @Override
    public Course getCourseById(UUID id) {
        return courseRepository.findById(id).orElseThrow(() -> new RuntimeException("Course not found"));
    }

    @Override
    public Course createCourse(Course c) {
        return courseRepository.save(c);
    }

    @Override
    public Course updateCourse(UUID id, Course c) {
        Course existing = getCourseById(id);
        existing.setTitle(c.getTitle());
        existing.setDescription(c.getDescription());
        existing.setThumbnailUrl(c.getThumbnailUrl());
        existing.setPublished(c.isPublished());
        return courseRepository.save(existing);
    }

    @Override
    public Course publishCourse(UUID id, boolean publish) {
        Course course = getCourseById(id);
        course.setPublished(publish);
        return courseRepository.save(course);
    }
}
