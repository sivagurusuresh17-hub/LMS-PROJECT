package com.example.coursedash.service;

import com.example.coursedash.model.Course;
import com.example.coursedash.repository.CourseRepository;
import com.example.coursedash.service.impl.CourseServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CourseServiceImplTest {

    @Mock
    private CourseRepository courseRepository;

    @InjectMocks
    private CourseServiceImpl courseService;

    @Test
    void listAllCourses_returnsAll() {
        Course c1 = new Course();
        c1.setTitle("A");
        Course c2 = new Course();
        c2.setTitle("B");

        when(courseRepository.findAll()).thenReturn(List.of(c1, c2));

        java.util.List<com.example.coursedash.model.Course> result = courseService.listAllCourses();

        assertEquals(2, result.size());
        verify(courseRepository, times(1)).findAll();
    }

    @Test
    void getCourseById_found() {
        UUID id = UUID.randomUUID();
        Course c = new Course();
        c.setId(id);
        c.setTitle("X");

        when(courseRepository.findById(id)).thenReturn(Optional.of(c));

        com.example.coursedash.model.Course res = courseService.getCourseById(id);
        assertEquals("X", res.getTitle());
        verify(courseRepository).findById(id);
    }

    @Test
    void publishCourse_setsPublished() {
        UUID id = UUID.randomUUID();
        Course c = new Course();
        c.setId(id);
        c.setPublished(false);

        when(courseRepository.findById(id)).thenReturn(Optional.of(c));
        when(courseRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        com.example.coursedash.model.Course res = courseService.publishCourse(id, true);
        assertTrue(res.isPublished());
        verify(courseRepository).save(any(Course.class));
    }
}
