package com.example.coursedash.config;

import com.example.coursedash.model.Course;
import com.example.coursedash.model.Role;
import com.example.coursedash.model.User;
import com.example.coursedash.repository.CourseRepository;
import com.example.coursedash.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataSeed {

    @Bean
    CommandLineRunner seed(UserRepository userRepo, CourseRepository courseRepo, PasswordEncoder encoder) {
        return args -> {
            if (userRepo.findByEmail("admin@lms.local").isEmpty()) {
                User admin = new User();
                admin.setEmail("admin@lms.local"); admin.setFullName("Admin"); admin.setRole(Role.ROLE_ADMIN);
                admin.setPasswordHash(encoder.encode("AdminPass1!"));
                userRepo.save(admin);
            }
            if (userRepo.findByEmail("instructor@lms.local").isEmpty()) {
                User ins = new User();
                ins.setEmail("instructor@lms.local"); ins.setFullName("Instructor"); ins.setRole(Role.ROLE_INSTRUCTOR);
                ins.setPasswordHash(encoder.encode("Instructor1!"));
                userRepo.save(ins);

                Course c = new Course();
                c.setTitle("Intro to CourseDash"); c.setDescription("Sample course"); c.setInstructor(ins);
                c.setSlug("intro-to-coursedash"); courseRepo.save(c);
            }
            if (userRepo.findByEmail("student@lms.local").isEmpty()) {
                User s = new User();
                s.setEmail("student@lms.local"); s.setFullName("Student"); s.setRole(Role.ROLE_STUDENT);
                s.setPasswordHash(encoder.encode("Student1!"));
                userRepo.save(s);
            }
        };
    }
}
